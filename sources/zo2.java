// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zo2 extends lz0 {
    public lfc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zo2(Context context, TLRPC.Chat chat, long j, qic qicVar) {
        super((stb) null, context, false);
        l09 l09Var;
        int i;
        int i2;
        l09 l09Var2;
        TLRPC.User X1 = zg7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = mhc.v(X1);
        this.R1 = ne2.V(M0);
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        this.k1.setTitle(E0());
        p0(xtb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, ol.M(3.0f), 0, ol.M(3.0f));
        frameLayout.setLayoutParams(new bd9(-1, -2));
        l09 l09Var3 = new l09(context, null);
        if (M0 != null) {
            l09Var = l09Var3;
            i = -1;
            l09Var.y(M0, null, M0.title, pf6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            l09Var = l09Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                l09Var2 = l09Var;
                l09Var2.y(X1, null, uh3.l(X1), pf6.M0(2131753141, null), false, false);
                frameLayout.addView(l09Var2, tye.c(-2.0f, i2));
                mc9 mc9Var = this.j1;
                int i3 = this.s0;
                mc9Var.setPadding(i3, 0, i3, ol.M(64.0f) + ol.n);
                this.j1.y1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                a61 a61Var = new a61(this.H0, context, true);
                if (chat == null) {
                    a61Var.setText(pf6.M0(ne2.w(27, chat) ? 2131751931 : 2131751928, null));
                } else {
                    a61Var.setText(pf6.M0(2131751896, null));
                }
                a61Var.f();
                a61Var.setOnClickListener(new c0(this, qicVar, chat, (byte) 25));
                this.b.addView(a61Var, tye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(12.0f) + ol.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        l09Var2 = l09Var;
        frameLayout.addView(l09Var2, tye.c(-2.0f, i2));
        mc9 mc9Var2 = this.j1;
        int i32 = this.s0;
        mc9Var2.setPadding(i32, 0, i32, ol.M(64.0f) + ol.n);
        this.j1.y1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        a61 a61Var2 = new a61(this.H0, context, true);
        if (chat == null) {
        }
        a61Var2.f();
        a61Var2.setOnClickListener(new c0(this, qicVar, chat, (byte) 25));
        this.b.addView(a61Var2, tye.f(48.0f, -1, 80, ol.M(12.0f) + this.s0, 0, ol.M(12.0f) + this.s0, ol.M(12.0f) + ol.n));
        this.O1.O(false);
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, false, new ba2(this, (byte) 7), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(this.S1 ? 2131751939 : 2131751934, null);
    }

    public final void T0(qic qicVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            qj.M(getContext(), this.H0, pf6.M0(2131751927, null), pf6.M0(this.R1 ? 2131751930 : 2131751929, null), pf6.M0(2131754479, null), new de7((Object) this, (Object) qicVar, z, (byte) 15)).show();
        } else {
            qicVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            mc9 mc9Var = this.j1;
            View Y0 = mc9Var.Y0(i);
            if (Y0 instanceof r79) {
                ((r79) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = mc9Var.Y0(this.T1 + 2);
            if (Y02 instanceof r79) {
                ((r79) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
