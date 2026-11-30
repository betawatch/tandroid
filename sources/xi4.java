// default package

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class xi4 extends cg3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final i04 C0 = new i04(this, 4);
    public mj0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // eq4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // eq4
    public final void F() {
        this.V = true;
        mj0 mj0Var = this.D0;
        mj0Var.w = 0;
        mj0Var.d(1);
        mj0 mj0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        al7 al7Var = mj0Var2.y;
        if (al7Var == null) {
            al7Var = new al7();
            mj0Var2.y = al7Var;
        }
        mj0.f(al7Var, q);
    }

    @Override // cg3
    public final Dialog P() {
        dd ddVar = new dd(K(), (byte) 0);
        ij0 ij0Var = this.D0.d;
        String str = null;
        String str2 = ij0Var != null ? ij0Var.a : null;
        pc pcVar = (pc) ddVar.c;
        pcVar.d = str2;
        View inflate = LayoutInflater.from(pcVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            ij0 ij0Var2 = this.D0.d;
            String str3 = ij0Var2 != null ? ij0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (kud.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            mj0 mj0Var = this.D0;
            String str4 = mj0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                ij0 ij0Var3 = mj0Var.d;
                if (ij0Var3 != null && (str = ij0Var3.c) == null) {
                    str = "";
                }
            }
        }
        lj0 lj0Var = new lj0(this);
        pcVar.f = str;
        pcVar.g = lj0Var;
        pcVar.k = inflate;
        id a0 = ddVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
    }

    public final int Q(int i) {
        Context n = n();
        hq4 k = k();
        if (n == null || k == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        n.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray obtainStyledAttributes = k.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @Override // cg3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        mj0 mj0Var = this.D0;
        al7 al7Var = mj0Var.v;
        if (al7Var == null) {
            al7Var = new al7();
            mj0Var.v = al7Var;
        }
        mj0.f(al7Var, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cg3, eq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        hq4 k = k();
        Object[] objArr = 0;
        if (k != null) {
            mj0 mj0Var = (mj0) new us8(k).n(mj0.class);
            this.D0 = mj0Var;
            al7 al7Var = mj0Var.x;
            if (al7Var == null) {
                al7Var = new al7();
                mj0Var.x = al7Var;
            }
            al7Var.d(this, new ui4((Object) this, (byte) (objArr == true ? 1 : 0)));
            mj0 mj0Var2 = this.D0;
            al7 al7Var2 = mj0Var2.y;
            if (al7Var2 == null) {
                al7Var2 = new al7();
                mj0Var2.y = al7Var2;
            }
            al7Var2.d(this, new jj3((Object) this, (byte) 4));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(wi4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
