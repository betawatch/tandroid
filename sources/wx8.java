// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx8 implements go4, vd, vz7, ux8, vmc, tf9, pb4, vi5, d5b, ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ wx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        j19 j19Var = profileActivity.e;
        if (j19Var.x || j19Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = hi6.M0(2131752015, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752020, null);
        alertDialog$Builder.j(hi6.M0(2131752058, null), new wx8(profileActivity, (byte) 1));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        profileActivity.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, null);
        }
        return true;
    }

    @Override // vi5
    public final void f(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.s7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new dx(arrayList2, (byte) 13), new dx(profileActivity, (byte) 14), new ua8((Object) profileActivity, (Object) arrayList2, (Object) hashSet, (byte) 15));
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.X1((Canvas) obj, profileActivity.a, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue());
    }

    @Override // ql7
    public final void n(boolean z) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        rv7 notificationCenter = profileActivity.getNotificationCenter();
        int i = rv7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(rv7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                j19 j19Var = profileActivity.e;
                j19Var.w.clear();
                lj7.e1().edit().remove("settingsSearchRecent2").commit();
                j19Var.f();
                break;
            case 2:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                goa.k = null;
                goa.l = null;
                goa.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                break;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                wy8 wy8Var = profileActivity.O;
                if (wy8Var != null) {
                    wy8Var.J();
                    break;
                }
                break;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (m41.a(profileActivity)) {
                    m41.d(profileActivity, true).j();
                    break;
                }
                break;
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        RectF rectF = ProfileActivity.s7;
        int i = nddVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.i7 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.i7 + profileActivity.h7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.F1();
            lpa lpaVar = profileActivity.O.b0;
            if (lpaVar != null) {
                lpaVar.setButtonOffset(profileActivity.i7 + profileActivity.h7);
            }
        }
        return ndd.b;
    }

    @Override // go4
    public final boolean run() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        return profileActivity.E2 != null || profileActivity.B2();
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        RectF rectF = ProfileActivity.s7;
        this.b.U3();
    }

    @Override // vi5
    public final void e(TLRPC.User user) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
