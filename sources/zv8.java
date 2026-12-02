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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zv8 extends foa {
    public boolean x2;
    public final /* synthetic */ ProfileActivity y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv8(ProfileActivity profileActivity, Context context, long j, xna xnaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, atb atbVar, wl0 wl0Var) {
        super(context, j, xnaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, atbVar, wl0Var);
        this.y2 = profileActivity;
    }

    @Override // foa
    public final void J0(SparseArray sparseArray) {
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            char c = (foa.t0(selectedTab) || selectedTab == 8) ? (char) 0 : selectedTab == 9 ? (char) 1 : (char) 65535;
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.K1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override // foa
    public final void K0() {
        FrameLayout frameLayout;
        zv8 zv8Var;
        ProfileActivity profileActivity = this.y2;
        if (!profileActivity.s1 || (frameLayout = profileActivity.z5[0]) == null || (zv8Var = profileActivity.O) == null) {
            return;
        }
        ProfileActivity.p3(frameLayout, 1.0f - zv8Var.getBottomButtonStoriesVisibility());
    }

    @Override // foa
    public final void N1(boolean z) {
        int i;
        int i2;
        super.N1(z);
        ProfileActivity profileActivity = this.y2;
        boolean z2 = profileActivity.t1;
        cla claVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.d(14)) {
            if (!this.x2 && (i2 = profileActivity.u1) > 0 && claVar != null) {
                this.x2 = true;
                claVar.Q = i2;
                claVar.e();
            }
            profileActivity.w1 = true;
            f1(14);
            return;
        }
        if (!profileActivity.t1 || !profileActivity.w1 || this.x2 || (i = profileActivity.u1) <= 0 || claVar == null) {
            return;
        }
        this.x2 = true;
        claVar.Q = i;
        claVar.e();
    }

    @Override // foa
    public final boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.y2.g(chatParticipant, z, false, view);
    }

    @Override // foa
    public final void Q0() {
        RectF rectF = ProfileActivity.Z6;
        this.y2.X3(true);
    }

    @Override // foa
    public final void R0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.y2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        gl.z2(parentActivity, i);
        profileActivity.a.G0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        profileActivity.Z.setPivotX(r0.getMeasuredWidth() / 2.0f);
        gl.U3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.i4(false);
    }

    @Override // foa
    public final void S0() {
        this.y2.W();
    }

    @Override // foa
    public final void T0(float f) {
        K0();
        ProfileActivity profileActivity = this.y2;
        zv8 zv8Var = profileActivity.O;
        if (zv8Var == null || !profileActivity.s1) {
            return;
        }
        if (profileActivity.z5[0] != null) {
            profileActivity.z5[0].setTranslationX(zv8Var.a0(8, true));
        }
        if (profileActivity.z5[1] != null) {
            profileActivity.z5[1].setTranslationX(profileActivity.O.a0(9, false));
        }
        profileActivity.K1(profileActivity.L6);
        profileActivity.J3();
    }

    @Override // foa
    public final int c1(int i) {
        RectF rectF = ProfileActivity.Z6;
        return i;
    }

    @Override // foa
    public final int getInitialTab() {
        return 8;
    }

    @Override // foa
    public final boolean h0() {
        ProfileActivity profileActivity = this.y2;
        return profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (fg7.s1(r6).k5() != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // foa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l1(boolean z) {
        int i;
        super.l1(z);
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.s1) {
            if (z) {
                r1(null);
            }
            this.P1 = z;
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
                        frameLayout.animate().translationY(!z2 ? ProfileActivity.a7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q53.h).setUpdateListener(new ws7(this, (byte) 20)).withEndAction(new b88((byte) 3, (Object) frameLayout, z2)).start();
                    }
                    z2 = false;
                    frameLayout.setVisibility(0);
                    frameLayout.animate().translationY(!z2 ? ProfileActivity.a7 : 0.0f).alpha(z2 ? 0.0f : 1.0f).setDuration(320L).setInterpolator(q53.h).setUpdateListener(new ws7(this, (byte) 20)).withEndAction(new b88((byte) 3, (Object) frameLayout, z2)).start();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.d3(new bj8(this, (byte) 14));
    }

    @Override // foa
    public final boolean r0() {
        return this.y2.s1;
    }

    @Override // foa
    public final boolean s0() {
        return this.y2.s1;
    }
}
