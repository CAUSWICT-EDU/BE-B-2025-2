## 기능 목록

### Car
> 자동차
- name : 이름
- loc : 움직인 위치(location)
- move : 전진 or stop(don't move)

## Race
> 경기 수행
- cars : 경기에 참여하는 car 목록
- round : 경기 시도 횟수
- playRound : 한 라운드를 수행
- playAllRound : 전체 라운드 수행하는 함수

## Start
> 시작 : 입력값 받음
- getCars : 경주할 자동차 이름을 입력받음(이름 쉽표 기준 구분)
- getRounds : 시도할 횟수 입력

## End
> 종료 : 경기 끝나고 Winner 출력
- printWinner : 승자를 출력하는 함수
- findWinner : 승자를 판별하는 함수