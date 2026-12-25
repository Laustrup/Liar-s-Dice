-- --
-- This script will create the schema along with the tables needed for the models in this application
-- At the moment there aren't any database version control, since it is all meant for simplicity
-- --

create schema liars_dice;

use liars_dice;

create table dices(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    eyes smallint not null
);

create table players(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    title varchar(255) not null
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
    dice_limit smallint not null,
    eyes_limit smallint not null default 6
);

create table games(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    game_rules_id binary(16) not null,
    winner_id binary(16),
    invite_number bigint unsigned not null default (uuid_short()) unique,
    started datetime not null,
    finished datetime,


    constraint fk_game_game_rules foreign key (game_rules_id) references game_rules(id)
        on delete cascade
        on update cascade,
    constraint fk_game_winner foreign key (winner_id) references players(id)
        on delete cascade
        on update cascade
);

create table turns(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    player_id binary(16) not null,
    game_id binary(16) not null,

    constraint fk_turn_player foreign key (player_id) references players(id)
        on delete cascade
        on update cascade,
    constraint fk_turn_game foreign key (game_id) references games(id)
        on delete cascade
        on update cascade
);

create table assumptions(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique,
    game_id binary(16) not null,
    amount smallint not null,
    eyes smallint not null,

    constraint fk_assumption_game foreign key (game_id) references games(id)
        on delete cascade
        on update cascade
);

create table rooms(
    id binary(16) not null default (uuid_to_bin(uuid(), 1)) primary key unique
);

create table player_rooms(
    player_id binary(16) not null unique,
    room_id binary(16) not null unique,
    chair tinyint(0) not null,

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