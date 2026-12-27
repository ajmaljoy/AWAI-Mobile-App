package com.example.awaimobileapp.model

import androidx.annotation.StringRes
import com.example.awaimobileapp.R

enum class Relationship(@StringRes val englishRes: Int, @StringRes val maoriRes: Int) {
    MOTHER(R.string.rel_mother, R.string.rel_mother_mi),
    FATHER(R.string.rel_father, R.string.rel_father_mi),
    GRANDMOTHER(R.string.rel_grandmother, R.string.rel_grandmother_mi),
    GRANDFATHER(R.string.rel_grandfather, R.string.rel_grandfather_mi),
    GUARDIAN(R.string.rel_guardian, R.string.rel_guardian_mi),
    AUNTY(R.string.rel_aunty, R.string.rel_aunty_mi),
    UNCLE(R.string.rel_uncle, R.string.rel_uncle_mi),
    IWI_SOCIAL_WORKER(R.string.rel_iwi_social_worker, R.string.rel_iwi_social_worker_mi),
    SOCIAL_WORKER(R.string.rel_social_worker, R.string.rel_social_worker_mi),
    FRIEND(R.string.rel_friend, R.string.rel_friend_mi),
    OTHER(R.string.rel_other, R.string.rel_other_mi)
}