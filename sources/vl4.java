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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class vl4 extends ni3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final gx3 C0 = new gx3(this, 6);
    public vk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // et4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // et4
    public final void F() {
        this.V = true;
        vk0 vk0Var = this.D0;
        vk0Var.w = 0;
        vk0Var.d(1);
        vk0 vk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        hr7 hr7Var = vk0Var2.y;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var2.y = hr7Var;
        }
        vk0.f(hr7Var, q);
    }

    @Override // ni3
    public final Dialog P() {
        qd qdVar = new qd(K(), (byte) 0);
        rk0 rk0Var = this.D0.d;
        String str = null;
        String str2 = rk0Var != null ? rk0Var.a : null;
        bd bdVar = (bd) qdVar.c;
        bdVar.d = str2;
        View inflate = LayoutInflater.from(bdVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            rk0 rk0Var2 = this.D0.d;
            String str3 = rk0Var2 != null ? rk0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (c6e.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            vk0 vk0Var = this.D0;
            String str4 = vk0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                rk0 rk0Var3 = vk0Var.d;
                if (rk0Var3 != null && (str = rk0Var3.c) == null) {
                    str = "";
                }
            }
        }
        uk0 uk0Var = new uk0(this);
        bdVar.f = str;
        bdVar.g = uk0Var;
        bdVar.k = inflate;
        ee a0 = qdVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
    }

    public final int Q(int i) {
        Context n = n();
        ht4 k = k();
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

    @Override // ni3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        vk0 vk0Var = this.D0;
        hr7 hr7Var = vk0Var.v;
        if (hr7Var == null) {
            hr7Var = new hr7();
            vk0Var.v = hr7Var;
        }
        vk0.f(hr7Var, Boolean.TRUE);
    }

    @Override // ni3, et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ht4 k = k();
        if (k != null) {
            vk0 vk0Var = (vk0) new wh8(k).p0(vk0.class);
            this.D0 = vk0Var;
            hr7 hr7Var = vk0Var.x;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.x = hr7Var;
            }
            hr7Var.d(this, new cq6(this, (byte) 29));
            vk0 vk0Var2 = this.D0;
            hr7 hr7Var2 = vk0Var2.y;
            if (hr7Var2 == null) {
                hr7Var2 = new hr7();
                vk0Var2.y = hr7Var2;
            }
            hr7Var2.d(this, new gm3((Object) this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(ul4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
