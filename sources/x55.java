// default package

import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x55 implements Continuation, l4a, vd, aj2, aa3, nw5, yic, wd1, OnSuccessListener, OnFailureListener, qf9, sz7, pf9, nb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x55(q65 q65Var, p32 p32Var) {
        this.a = (byte) 4;
        this.b = q65Var;
    }

    @Override // l4a
    public final ro6 S0() {
        byte b = this.a;
        return null;
    }

    @Override // l4a
    public final boolean T1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // aj2
    public final void a() {
        mm5 mm5Var = (mm5) this.b;
        float progress = 1.0f - (mm5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = mm5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        mm5Var.invalidate();
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override // aa3
    public final ca3 createDataSource() {
        return ((aa3) ((ui9) this.b).a).createDataSource();
    }

    @Override // nw5
    public final boolean d(ul4 ul4Var, int i, Bundle bundle) {
        ny2 ny2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((pw5) ul4Var.b).h();
                Parcelable parcelable = (Parcelable) ((pw5) ul4Var.b).l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        pw5 pw5Var = (pw5) ul4Var.b;
        ClipData clipData = new ClipData(pw5Var.getDescription(), new ClipData.Item(pw5Var.e()));
        if (i2 >= 31) {
            ny2Var = new my2(clipData, 2);
        } else {
            oy2 oy2Var = new oy2();
            oy2Var.b = clipData;
            oy2Var.c = (byte) 2;
            ny2Var = oy2Var;
        }
        ny2Var.c(pw5Var.i());
        ny2Var.setExtras(bundle);
        return jrc.j(hqVar, ny2Var.build()) == null;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        int a0;
        ef6 ef6Var = (ef6) this.b;
        ArrayList arrayList = ef6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ye6 ye6Var = (ye6) arrayList.get(i);
        int i2 = ye6Var.a;
        int i3 = ye6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (we6.f()) {
                ef6Var.e = m41.b0(ef6Var).M(new mi0(0.1f, vxb.v0(null, vxb.S5, false)), fi6.M0(2131748587, null)).j();
                return;
            }
            if (ye6Var.a == 3 && Integer.bitCount(i3) > 1 && (!fi6.a0 ? f >= view.getMeasuredWidth() - bm.M(75.0f) : f <= bm.M(75.0f)) && (a0 = ef6Var.a0(i3)) != -1) {
                ef6Var.n[a0] = !r6[a0];
                ef6Var.e0();
                ef6Var.d0();
                return;
            }
            boolean z = (we6.d(true) & i3) > 0;
            int d = we6.d(true);
            we6.i = !z ? d | i3 : d & (~i3);
            we6.k();
            ef6Var.e0();
        } else if (i2 == 5 && ye6Var.f) {
            SharedPreferences e1 = ij7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            doa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((pub) view).setChecked(z3);
        }
        j45.f();
    }

    @Override // wd1
    public final long get() {
        return ((vk8) ((t64) this.b).a).getCaptionsVideoPosition();
    }

    @Override // yic
    public final void i() {
        vk8 vk8Var = (vk8) this.b;
        TextView textView = vk8Var.Z0;
        boolean a = vk8Var.g0.a();
        ImageView imageView = vk8Var.X0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((jj5) obj).a0(true);
                break;
            case 14:
                uz5 uz5Var = (uz5) obj;
                ro6 ro6Var = uz5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < ro6Var.m(); i3++) {
                    arrayList.add(ij7.s1(uz5Var.a).X1(Long.valueOf(ro6Var.j(i3))));
                }
                ti5 ti5Var = uz5Var.b2;
                if (ti5Var != null) {
                    ti5Var.f(0, arrayList);
                }
                uz5Var.dismiss();
                break;
            case 17:
                ((li8) obj).run();
                break;
            case 19:
                ((z46) obj).a.K1.p();
                break;
            case 23:
                String str = LaunchActivity.D1;
                bm.g((StringBuilder) obj);
                break;
            case 26:
                vl6 vl6Var = (vl6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", vl6Var.J);
                bundle.putString("ephone", vl6Var.K);
                bundle.putString("phoneFormated", vl6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = vl6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = vl6Var.N;
                vl6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new nl6(vl6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 27:
                dm6 dm6Var = (dm6) obj;
                dm6Var.E.Q1(dm6Var.s, dm6Var.w, dm6Var.x);
                break;
            default:
                wm6 wm6Var = (wm6) obj;
                io6 io6Var = wm6Var.H;
                io6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) io6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new p75(wm6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((o56) this.b).k(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((p56) this.b).a((String) obj);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        p86 p86Var = (p86) this.b;
        sw5 I0 = bm.I0(eddVar, false);
        if (!p86Var.a.equals(I0)) {
            p86Var.a = I0;
            p86Var.requestLayout();
        }
        int childCount = p86Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            jrc.b(p86Var.getChildAt(i), eddVar);
        }
        return eddVar;
    }

    @Override // l4a
    public final void s(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                xi5 xi5Var = (xi5) obj;
                zi5 zi5Var = xi5Var.J;
                zi5Var.v0(xi5Var.I);
                if (xi5Var.h == null && !xi5Var.f.e() && xi5Var.b() == 0) {
                    zi5Var.s.e(false, true);
                }
                xi5Var.f();
                break;
            default:
                qz5 qz5Var = (qz5) obj;
                uz5 uz5Var = qz5Var.n;
                uz5Var.E0(qz5Var.f - 1);
                if (qz5Var.h == null && !qz5Var.e.e() && qz5Var.b() <= 2) {
                    uz5Var.p1.e(false, true);
                }
                qz5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        mo2 mo2Var = (mo2) this.b;
        mo2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((om4) ((pm4) mo2Var.d)).c.u().delete();
        return mo2Var.E();
    }

    @Override // l4a
    public final ro6 u1() {
        byte b = this.a;
        return null;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        yp6 yp6Var = (yp6) this.b;
        yp6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
        yp6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ x55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override // nb4
    public final void F(float f, int i) {
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
