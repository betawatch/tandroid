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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wx8 extends bqa {
    public final /* synthetic */ ProfileActivity A2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx8(ProfileActivity profileActivity, Context context, long j, tpa tpaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, hvb hvbVar, jm0 jm0Var) {
        super(context, j, tpaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, hvbVar, jm0Var);
        this.A2 = profileActivity;
    }

    @Override // bqa
    public final void N0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.A2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (bqa.x0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.K1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override // bqa
    public final void O0() {
        FrameLayout frameLayout;
        wx8 wx8Var;
        ProfileActivity profileActivity = this.A2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.z5[0]) == null || (wx8Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.p3(frameLayout, 1.0f - wx8Var.getBottomButtonStoriesVisibility());
    }

    @Override // bqa
    public final boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.A2.g(chatParticipant, z, false, view);
    }

    @Override // bqa
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.A2;
        boolean z2 = profileActivity.t1;
        ana anaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.d(14)) {
            if (!this.z2 && (i2 = profileActivity.u1) > 0 && anaVar != null) {
                this.z2 = true;
                anaVar.Q = i2;
                anaVar.e();
            }
            profileActivity.w1 = true;
            j1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.z2 || (i = profileActivity.u1) <= 0 || anaVar == null) {
            return;
        }
        this.z2 = true;
        anaVar.Q = i;
        anaVar.e();
    }

    @Override // bqa
    public final void U0() {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.A2;
        profileActivity.X3(true);
        wx8 wx8Var = profileActivity.O;
        boolean z = wx8Var != null && wx8Var.r0();
        if (profileActivity.u6 != z) {
            profileActivity.u6 = z;
            if (z) {
                profileActivity.k3(false);
                pl.e3(new ha6(profileActivity, (byte) 4));
            }
        }
    }

    @Override // bqa
    public final void V0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.A2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        pl.A2(parentActivity, i);
        profileActivity.a.G0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        profileActivity.Z.setPivotX(r0.getMeasuredWidth() / 2.0f);
        pl.V3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.i4(false);
    }

    @Override // bqa
    public final void W0() {
        this.A2.W();
    }

    @Override // bqa
    public final void X0(float f) {
        O0();
        ProfileActivity profileActivity = this.A2;
        wx8 wx8Var = profileActivity.O;
        if (wx8Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.z5[0] != null) {
            profileActivity.z5[0].setTranslationX(wx8Var.c0(8, true));
        }
        if (profileActivity.z5[1] != null) {
            profileActivity.z5[1].setTranslationX(profileActivity.O.c0(9, false));
        }
        profileActivity.K1(profileActivity.M6);
        profileActivity.J3();
    }

    @Override // bqa
    public final int g1(int i) {
        RectF rectF = ProfileActivity.a7;
        return i;
    }

    @Override // bqa
    public final int getInitialTab() {
        return 8;
    }

    @Override // bqa
    public final boolean k0() {
        ProfileActivity profileActivity = this.A2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pl.e3(new vj8(this, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (kh7.s1(r6).l5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // bqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p1(boolean z) {
        int i;
        super.p1(z);
        ProfileActivity profileActivity = this.A2;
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.b7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63.h).setUpdateListener(new pd6(this, (byte) 24)).withEndAction(new z98((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.b7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63.h).setUpdateListener(new pd6(this, (byte) 24)).withEndAction(new z98((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // bqa
    public final boolean v0() {
        return this.A2.s1;
    }

    @Override // bqa
    public final boolean w0() {
        return this.A2.s1;
    }
}
