create table movie_test(
  m_no number(3) primary key,
  m_title varchar2(30 char) not null,
  m_actor varchar2(30 char) not null,
  m_img varchar2(200 char) not null,
  m_story varchar2(500 char) not null
);

create sequence movie_test_Seq;

insert into movie_test values (movie_test_Seq.nextval,'프레데터', '아놀드 슈와제네거', 'a.jpg', '프레데터가 사냥을 함');
insert into movie_test values (movie_test_Seq.nextval,'에일리언', '시고니 위버', 'alien.jpg', '에일리언이 사람을 죽임');
insert into movie_test values (movie_test_Seq.nextval,'터미네이터', '아놀드 슈와제네거', 'terminator.jpg', '미래에서 온 로봇이 인간을 제거하려 함');
insert into movie_test values (movie_test_Seq.nextval,'매트릭스', '키아누 리브스', 'matrix.jpg', '가상 현실 속에서 인간이 기계와 싸움');
insert into movie_test values (movie_test_Seq.nextval,'다크 나이트', '크리스찬 베일', 'darkknight.jpg', '배트맨과 조커의 대결');
insert into movie_test values (movie_test_Seq.nextval,'인셉션', '레오나르도 디카프리오', 'inception.jpg', '꿈 속에서 정보를 훔치는 작전');
insert into movie_test values (movie_test_Seq.nextval,'인터스텔라', '매튜 맥커너히', 'interstellar.jpg', '인류를 구하기 위한 우주 탐험');
insert into movie_test values (movie_test_Seq.nextval,'어벤져스', '로버트 다우니 주니어', 'avengers.jpg', '히어로들이 모여 지구를 지킴');
insert into movie_test values (movie_test_Seq.nextval,'아이언맨', '로버트 다우니 주니어', 'ironman.jpg', '억만장자가 슈트를 입고 히어로가 됨');
insert into movie_test values (movie_test_Seq.nextval,'타이타닉', '레오나르도 디카프리오', 'titanic.jpg', '침몰하는 배에서의 사랑 이야기');

select * from movie_test;