// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xy8 extends rsa {
    public boolean C2;
    public final /* synthetic */ ProfileActivity D2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy8(ProfileActivity profileActivity, Context context, long j, jsa jsaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, l09 l09Var, tm0 tm0Var) {
        super(context, j, jsaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, l09Var, tm0Var);
        this.D2 = profileActivity;
    }

    @Override // rsa
    public final void N0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.D2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (rsa.x0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.Q1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override // rsa
    public final void O0() {
        FrameLayout frameLayout;
        xy8 xy8Var;
        ProfileActivity profileActivity = this.D2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.z5[0]) == null || (xy8Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.A3(frameLayout, 1.0f - xy8Var.getBottomButtonStoriesVisibility());
    }

    @Override // rsa
    public final boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.D2.g(chatParticipant, z, false, view);
    }

    @Override // rsa
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.D2;
        boolean z2 = profileActivity.t1;
        mpa mpaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.e(14)) {
            if (!this.C2 && (i2 = profileActivity.u1) > 0 && mpaVar != null) {
                this.C2 = true;
                mpaVar.R = i2;
                mpaVar.e();
            }
            profileActivity.w1 = true;
            j1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.C2 || (i = profileActivity.u1) <= 0 || mpaVar == null) {
            return;
        }
        this.C2 = true;
        mpaVar.R = i;
        mpaVar.e();
    }

    @Override // rsa
    public final void U0() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.D2;
        profileActivity.i4(true);
        xy8 xy8Var = profileActivity.O;
        boolean z = xy8Var != null && xy8Var.r0();
        if (profileActivity.M6 != z) {
            profileActivity.M6 = z;
            if (z) {
                profileActivity.v3(false);
                bm.f3(new qc6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // rsa
    public final void V0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.D2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        bm.B2(parentActivity, i);
        profileActivity.a.H0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        profileActivity.Z.setPivotX(r0.getMeasuredWidth() / 2.0f);
        bm.W3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.t4(false);
    }

    @Override // rsa
    public final void W0() {
        this.D2.W();
    }

    @Override // rsa
    public final void X0(float f) {
        O0();
        ProfileActivity profileActivity = this.D2;
        xy8 xy8Var = profileActivity.O;
        if (xy8Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.z5[0] != null) {
            profileActivity.z5[0].setTranslationX(xy8Var.c0(8, true));
        }
        if (profileActivity.z5[1] != null) {
            profileActivity.z5[1].setTranslationX(profileActivity.O.c0(9, false));
        }
        profileActivity.Q1(profileActivity.e7);
        profileActivity.U3();
    }

    @Override // rsa
    public final int g1(int i) {
        RectF rectF = ProfileActivity.s7;
        return i;
    }

    @Override // rsa
    public final int getInitialTab() {
        return 8;
    }

    @Override // rsa
    public final boolean k0() {
        ProfileActivity profileActivity = this.D2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.f3(new hl8(this, (byte) 20));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (mj7.s1(r6).l5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // rsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1(boolean z) {
        int i;
        super.p1(z);
        ProfileActivity profileActivity = this.D2;
        if (profileActivity.s1) {
            if (z) {
                w1(null);
            }
            this.R1 = z;
            int selectedTab = getSelectedTab() - 8;
            if (selectedTab >= 0) {
                boolean z2 = true;
                if (selectedTab <= 1) {
                    FrameLayout frameLayout = profileActivity.z5[selectedTab];
                    if (!z) {
                        if (selectedTab == 0) {
                            i = ((e) profileActivity).currentAccount;
                        }
                        frameLayout.setVisibility(0);
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.t7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73.h).setUpdateListener(new tf6(this, (byte) 26)).withEndAction(new ic8((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.t7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73.h).setUpdateListener(new tf6(this, (byte) 26)).withEndAction(new ic8((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // rsa
    public final boolean v0() {
        return this.D2.s1;
    }

    @Override // rsa
    public final boolean w0() {
        return this.D2.s1;
    }
}
