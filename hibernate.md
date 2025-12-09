### Info of hibernate lifecycle

create entity obj --> transient state
save --> persistant state
commit --> save in db (automatically)

detach state --> (if you call on persistent obj then if will not look or give priority to obj for save)

remove --> if you call on persistent obj it will totally remove

if you call get() or load() to get obj from db then that obj goes in persistent state
