// default package

import android.animation.ValueAnimator;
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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w55 implements nz4, a78, fa5, we, Continuation, vca, el2, ic3, q26, xsc, lf1, OnSuccessListener, OnFailureListener, kn9, jn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w55(pc5 pc5Var, zz1 zz1Var) {
        this.a = (byte) 8;
        this.b = pc5Var;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // vca
    public final jv6 G0() {
        byte b = this.a;
        return null;
    }

    @Override // xsc
    public final void a() {
        fs8 fs8Var = (fs8) this.b;
        TextView textView = fs8Var.d1;
        boolean a = fs8Var.j0.a();
        ImageView imageView = fs8Var.a1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // q26
    public final boolean b(mo4 mo4Var, int i, Bundle bundle) {
        t03 t03Var;
        ir irVar = (ir) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((s26) mo4Var.b).c();
                Parcelable parcelable = (Parcelable) ((s26) mo4Var.b).e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        s26 s26Var = (s26) mo4Var.b;
        ClipData clipData = new ClipData(s26Var.getDescription(), new ClipData.Item(s26Var.b()));
        if (i2 >= 31) {
            t03Var = new s03(clipData, 2);
        } else {
            u03 u03Var = new u03();
            u03Var.b = clipData;
            u03Var.c = (byte) 2;
            t03Var = u03Var;
        }
        t03Var.c(s26Var.d());
        t03Var.setExtras(bundle);
        return b3d.j(irVar, t03Var.build()) == null;
    }

    @Override // nz4
    public final void c(int i) {
        g65 g65Var = (g65) this.b;
        int M = cn.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - cn.M(8.0f);
        }
        if (M == g65Var.K1) {
            return;
        }
        g65Var.K1 = M;
        ValueAnimator valueAnimator = g65Var.L1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!g65Var.s1.isLaidOut()) {
            g65Var.G0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(g65Var.J1, M);
        g65Var.L1 = ofInt;
        ofInt.addUpdateListener(new lh4((Object) g65Var, (byte) 13));
        g65Var.L1.setDuration(350L);
        g65Var.L1.setInterpolator(k93.h);
        g65Var.L1.start();
    }

    @Override // ic3
    public final kc3 createDataSource() {
        return ((ic3) ((ob5) this.b).a).createDataSource();
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).r0(i, view);
    }

    @Override // el2
    public final void e() {
        ms5 ms5Var = (ms5) this.b;
        float progress = 1.0f - (ms5Var.w.getProgress() * 0.143f);
        yg0 yg0Var = ms5Var.a;
        yg0Var.setScaleX(progress);
        yg0Var.setScaleY(progress);
        ms5Var.invalidate();
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        int g0;
        ul6 ul6Var = (ul6) this.b;
        ArrayList arrayList = ul6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ol6 ol6Var = (ol6) arrayList.get(i);
        int i2 = ol6Var.a;
        int i3 = ol6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (ml6.f()) {
                ul6Var.e = b61.b0(ul6Var).M(new yj0(0.1f, d7c.v0(null, d7c.S5, false)), uo6.M0(2131748508, null)).j();
                return;
            }
            if (ol6Var.a == 3 && Integer.bitCount(i3) > 1 && (!uo6.a0 ? f >= view.getMeasuredWidth() - cn.M(75.0f) : f <= cn.M(75.0f)) && (g0 = ul6Var.g0(i3)) != -1) {
                ul6Var.n[g0] = !r6[g0];
                ul6Var.k0();
                ul6Var.j0();
                return;
            }
            boolean z = (ml6.d(true) & i3) > 0;
            int d = ml6.d(true);
            ml6.i = !z ? d | i3 : d & (~i3);
            ml6.k();
            ul6Var.k0();
        } else if (i2 == 5 && ol6Var.f) {
            SharedPreferences g1 = cq7.g1();
            boolean z2 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            xwa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((w3c) view).setChecked(z3);
        }
        ia5.f();
    }

    @Override // lf1
    public final long get() {
        return ((fs8) ((jo4) this.b).b).getCaptionsVideoPosition();
    }

    @Override // vca
    public final boolean h1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // fa5
    public final int i() {
        return d7c.u0(d7c.U6, ((e85) this.b).K0);
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // vca
    public final void l(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                yo5 yo5Var = (yo5) obj;
                ap5 ap5Var = yo5Var.M;
                ap5Var.C0(yo5Var.L);
                if (yo5Var.h == null && !yo5Var.f.e() && yo5Var.b() == 0) {
                    ap5Var.s.e(false, true);
                }
                yo5Var.f();
                break;
            default:
                d66 d66Var = (d66) obj;
                h66 h66Var = d66Var.n;
                h66Var.F0(d66Var.f - 1);
                if (d66Var.h == null && !d66Var.e.e() && d66Var.b() <= 2) {
                    h66Var.s1.e(false, true);
                }
                d66Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((dc6) this.b).j(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((ec6) this.b).a((String) obj);
    }

    @Override // vca
    public final jv6 t0() {
        byte b = this.a;
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        pq2 pq2Var = (pq2) this.b;
        pq2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((nr4) ((or4) pq2Var.d)).c.n().delete();
        return pq2Var.F();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((e95) obj).A0();
                break;
            case 13:
                ((kp5) obj).g0(true);
                break;
            case 18:
                h66 h66Var = (h66) obj;
                jv6 jv6Var = h66Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jv6Var.m(); i2++) {
                    arrayList.add(cq7.w1(h66Var.a).b2(Long.valueOf(jv6Var.j(i2))));
                }
                uo5 uo5Var = h66Var.e2;
                if (uo5Var != null) {
                    uo5Var.f(0, arrayList);
                }
                h66Var.dismiss();
                break;
            case 21:
                ((vp8) obj).run();
                break;
            case 23:
                ((ob6) obj).a.O1.p();
                break;
            default:
                String str = LaunchActivity.I1;
                cn.g((StringBuilder) obj);
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((j75) obj).q1.j(ipdVar);
                return ipd.b;
            default:
                ef6 ef6Var = (ef6) obj;
                x26 J0 = cn.J0(ipdVar, false);
                if (!ef6Var.a.equals(J0)) {
                    ef6Var.a = J0;
                    ef6Var.requestLayout();
                }
                int childCount = ef6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    b3d.b(ef6Var.getChildAt(i), ipdVar);
                }
                return ipdVar;
        }
    }

    public /* synthetic */ w55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void g(ArrayList arrayList) {
    }

    private final void h(ArrayList arrayList) {
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
