// default package

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vp4 extends aq2 {
    public boolean P;
    public boolean Q;
    public final se3 N = new se3((Object) new up4(this), (byte) 8);
    public final t46 O = new t46(this);
    public boolean R = true;

    public vp4() {
        final byte b = 1;
        ((cq) this.e.d).f("android:support:lifecycle", new sp2(this, b));
        final byte b2 = 0;
        o(new dt2(this) { // from class: tp4
            public final /* synthetic */ vp4 b;

            {
                this.b = this;
            }

            @Override // dt2
            public final void accept(Object obj) {
                byte b3 = b2;
                vp4 vp4Var = this.b;
                switch (b3) {
                    case 0:
                        vp4Var.N.n0();
                        break;
                    default:
                        vp4Var.N.n0();
                        break;
                }
            }
        });
        this.I.add(new dt2(this) { // from class: tp4
            public final /* synthetic */ vp4 b;

            {
                this.b = this;
            }

            @Override // dt2
            public final void accept(Object obj) {
                byte b3 = b;
                vp4 vp4Var = this.b;
                switch (b3) {
                    case 0:
                        vp4Var.N.n0();
                        break;
                    default:
                        vp4Var.N.n0();
                        break;
                }
            }
        });
        tp2 tp2Var = new tp2(this, b);
        bw2 bw2Var = this.b;
        bw2Var.getClass();
        if (((aq2) bw2Var.c) != null) {
            tp2Var.a();
        }
        ((CopyOnWriteArraySet) bw2Var.b).add(tp2Var);
    }

    public static boolean u(uq4 uq4Var) {
        boolean z = false;
        for (sp4 sp4Var : uq4Var.c.G()) {
            if (sp4Var != null) {
                up4 up4Var = sp4Var.O;
                if ((up4Var == null ? null : up4Var.e) != null) {
                    z |= u(sp4Var.l());
                }
                if (sp4Var.h0.b.compareTo(i46.d) >= 0) {
                    t46 t46Var = sp4Var.h0;
                    t46Var.d("setCurrentState");
                    t46Var.f(i46.c);
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (r0.equals("--dump-dumpable") != false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.P);
        printWriter.print(" mResumed=");
        printWriter.print(this.Q);
        printWriter.print(" mStopped=");
        printWriter.print(this.R);
        if (getApplication() != null) {
            new nf3(this, f()).L(str3, printWriter);
        }
        ((up4) this.N.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // aq2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.n0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // aq2, zp2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(h46.ON_CREATE);
        vq4 vq4Var = ((up4) this.N.b).d;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        wp4 wp4Var = (wp4) ((up4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        return wp4Var == null ? super.onCreateView(str, context, attributeSet) : wp4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((up4) this.N.b).d.l();
        this.O.e(h46.ON_DESTROY);
    }

    @Override // aq2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((up4) this.N.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((up4) this.N.b).d.u(5);
        this.O.e(h46.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(h46.ON_RESUME);
        vq4 vq4Var = ((up4) this.N.b).d;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(7);
    }

    @Override // aq2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.n0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        se3 se3Var = this.N;
        se3Var.n0();
        super.onResume();
        this.Q = true;
        ((up4) se3Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        se3 se3Var = this.N;
        se3Var.n0();
        up4 up4Var = (up4) se3Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            vq4 vq4Var = up4Var.d;
            vq4Var.H = false;
            vq4Var.I = false;
            vq4Var.O.g = false;
            vq4Var.u(4);
        }
        up4Var.d.A(true);
        this.O.e(h46.ON_START);
        vq4 vq4Var2 = up4Var.d;
        vq4Var2.H = false;
        vq4Var2.I = false;
        vq4Var2.O.g = false;
        vq4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.n0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (u(t())) {
        }
        vq4 vq4Var = ((up4) this.N.b).d;
        vq4Var.I = true;
        vq4Var.O.g = true;
        vq4Var.u(4);
        this.O.e(h46.ON_STOP);
    }

    public final vq4 t() {
        return ((up4) this.N.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        wp4 wp4Var = (wp4) ((up4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return wp4Var == null ? super.onCreateView(view, str, context, attributeSet) : wp4Var;
    }
}
