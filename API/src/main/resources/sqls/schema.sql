create schema liars_dice;

use liars_dice;

create table dices(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    eyes smallint not null
);

create table players(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique
);

create table player_dices(
    dice_id binary(16) not null unique,
    player_id binary(16) not null unique,

    primary key (dice_id, player_id),
    constraint fk_player_dices_dice foreign key (dice_id) references dices(id)
        on delete cascade
        on update cascade,
    constraint fk_player_dices_player foreign key (player_id) references players(id)
        on delete cascade
        on update cascade
);

create table game_rules(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    dice_limit tinyint(0) not null,
    eyes_limit tinyint(0) not null default 6
);

create table games(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    game_rules_id binary(16) not null,
    started datetime not null,
    finished datetime,

    constraint fk_game_game_rules foreign key (game_rules_id) references game_rules(id)
        on delete cascade
        on update cascade
);

create table rooms(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique
);

create table player_rooms(
    player_id binary(16) not null unique,
    room_id binary(16) not null unique,

    primary key (player_id, room_id),
    constraint fk_player_room_player foreign key (player_id) references players(id)
        on delete cascade
        on update cascade,
    constraint fk_player_room_room foreign key (room_id) references rooms(id)
        on delete cascade
        on update cascade
);

create table game_rooms(
    game_id binary(16) not null unique,
    room_id binary(16) not null unique,

    primary key (game_id, room_id),
    constraint fk_game_room_game foreign key (game_id) references games(id)
        on delete cascade
        on update cascade,
    constraint fk_game_room_room foreign key (room_id) references rooms(id)
        on delete cascade
        on update cascade
);