// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zq2 extends k01 {
    public ksc R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zq2(Context context, TLRPC.Chat chat, long j, yvc yvcVar) {
        super((f6c) null, context, false);
        cb9 cb9Var;
        int i;
        int i2;
        cb9 cb9Var2;
        TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-j));
        this.V1 = muc.v(X1);
        this.U1 = dg2.V(M0);
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        this.n1.setTitle(E0());
        o0(j6c.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, cm.M(3.0f), 0, cm.M(3.0f));
        frameLayout.setLayoutParams(new on9(-1, -2));
        cb9 cb9Var3 = new cb9(context, null);
        if (M0 != null) {
            cb9Var = cb9Var3;
            i = -1;
            cb9Var.x(M0, null, M0.title, on6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            cb9Var = cb9Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                cb9Var2 = cb9Var;
                cb9Var2.x(X1, null, gl3.l(X1), on6.M0(2131753143, null), false, false);
                frameLayout.addView(cb9Var2, zdf.c(-2.0f, i2));
                bn9 bn9Var = this.m1;
                int i3 = this.v0;
                bn9Var.setPadding(i3, 0, i3, cm.M(64.0f) + cm.n);
                this.m1.y1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 15));
                f71 f71Var = new f71(this.K0, context, true);
                if (chat == null) {
                    f71Var.setText(on6.M0(dg2.w(27, chat) ? 2131751933 : 2131751930, null));
                } else {
                    f71Var.setText(on6.M0(2131751898, null));
                }
                f71Var.f();
                f71Var.setOnClickListener(new b0(this, yvcVar, chat, (byte) 25));
                this.b.addView(f71Var, zdf.f(48.0f, -1, 80, cm.M(12.0f) + this.v0, 0, cm.M(12.0f) + this.v0, cm.M(12.0f) + cm.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        cb9Var2 = cb9Var;
        frameLayout.addView(cb9Var2, zdf.c(-2.0f, i2));
        bn9 bn9Var2 = this.m1;
        int i32 = this.v0;
        bn9Var2.setPadding(i32, 0, i32, cm.M(64.0f) + cm.n);
        this.m1.y1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 15));
        f71 f71Var2 = new f71(this.K0, context, true);
        if (chat == null) {
        }
        f71Var2.f();
        f71Var2.setOnClickListener(new b0(this, yvcVar, chat, (byte) 25));
        this.b.addView(f71Var2, zdf.f(48.0f, -1, 80, cm.M(12.0f) + this.v0, 0, cm.M(12.0f) + this.v0, cm.M(12.0f) + cm.n));
        this.R1.O(false);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, false, new ob2(this, (byte) 7), this.K0);
        this.R1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return on6.M0(this.V1 ? 2131751941 : 2131751936, null);
    }

    public final void T0(yvc yvcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            ek.M(getContext(), this.K0, on6.M0(2131751929, null), on6.M0(this.U1 ? 2131751932 : 2131751931, null), on6.M0(2131754479, null), new hm7((Object) this, (Object) yvcVar, z, (byte) 16)).show();
        } else {
            yvcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            bn9 bn9Var = this.m1;
            View a1 = bn9Var.a1(i);
            if (a1 instanceof hi9) {
                ((hi9) a1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View a12 = bn9Var.a1(this.W1 + 2);
            if (a12 instanceof hi9) {
                ((hi9) a12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
