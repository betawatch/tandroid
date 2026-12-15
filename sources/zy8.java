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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zy8 extends tsa {
    public boolean C2;
    public final /* synthetic */ ProfileActivity D2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy8(ProfileActivity profileActivity, Context context, long j, lsa lsaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, n09 n09Var, tm0 tm0Var) {
        super(context, j, lsaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, n09Var, tm0Var);
        this.D2 = profileActivity;
    }

    @Override // tsa
    public final void N0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.D2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (tsa.x0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.Q1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override // tsa
    public final void O0() {
        FrameLayout frameLayout;
        zy8 zy8Var;
        ProfileActivity profileActivity = this.D2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.z5[0]) == null || (zy8Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.A3(frameLayout, 1.0f - zy8Var.getBottomButtonStoriesVisibility());
    }

    @Override // tsa
    public final boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.D2.g(chatParticipant, z, false, view);
    }

    @Override // tsa
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.D2;
        boolean z2 = profileActivity.t1;
        opa opaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.e(14)) {
            if (!this.C2 && (i2 = profileActivity.u1) > 0 && opaVar != null) {
                this.C2 = true;
                opaVar.R = i2;
                opaVar.e();
            }
            profileActivity.w1 = true;
            j1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.C2 || (i = profileActivity.u1) <= 0 || opaVar == null) {
            return;
        }
        this.C2 = true;
        opaVar.R = i;
        opaVar.e();
    }

    @Override // tsa
    public final void U0() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.D2;
        profileActivity.i4(true);
        zy8 zy8Var = profileActivity.O;
        boolean z = zy8Var != null && zy8Var.r0();
        if (profileActivity.M6 != z) {
            profileActivity.M6 = z;
            if (z) {
                profileActivity.v3(false);
                bm.f3(new sc6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // tsa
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

    @Override // tsa
    public final void W0() {
        this.D2.W();
    }

    @Override // tsa
    public final void X0(float f) {
        O0();
        ProfileActivity profileActivity = this.D2;
        zy8 zy8Var = profileActivity.O;
        if (zy8Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.z5[0] != null) {
            profileActivity.z5[0].setTranslationX(zy8Var.c0(8, true));
        }
        if (profileActivity.z5[1] != null) {
            profileActivity.z5[1].setTranslationX(profileActivity.O.c0(9, false));
        }
        profileActivity.Q1(profileActivity.e7);
        profileActivity.U3();
    }

    @Override // tsa
    public final int g1(int i) {
        RectF rectF = ProfileActivity.s7;
        return i;
    }

    @Override // tsa
    public final int getInitialTab() {
        return 8;
    }

    @Override // tsa
    public final boolean k0() {
        ProfileActivity profileActivity = this.D2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.f3(new il8(this, (byte) 21));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (oj7.s1(r6).l5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // tsa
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.t7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73.h).setUpdateListener(new vf6(this, (byte) 26)).withEndAction(new kc8((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.t7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(f73.h).setUpdateListener(new vf6(this, (byte) 26)).withEndAction(new kc8((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // tsa
    public final boolean v0() {
        return this.D2.s1;
    }

    @Override // tsa
    public final boolean w0() {
        return this.D2.s1;
    }
}
