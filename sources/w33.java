// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w33 extends mz0 {
    public final boolean O1;
    public final xz5 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public lfc V1;
    public final boolean W1;
    public u1 X1;

    public w33(e eVar, TLRPC.Peer peer, long j, boolean z, xz5 xz5Var) {
        super(eVar, false);
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = xz5Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-j));
        boolean z2 = M0 != null && M0.creator;
        this.W1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(qf6.M0(2131743091, null));
        uub.X(textView, wtb.Ji, this.H0);
        int M = pl.M(8.0f);
        int i = wtb.Fi;
        int v0 = wtb.v0(i, this.H0);
        int i2 = wtb.d6;
        int o = mo2.o(wtb.w0(null, i2, false), es7.E1);
        fg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
        qub M2 = uub.M(i);
        qub g = uub.g(i2, es7.E1);
        stb stbVar = this.H0;
        textView.setBackground(i0);
        uub.j(textView, i0, M2, g, stbVar);
        this.b.addView(textView, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z2 ? 52 : 0) + 12));
        textView.setOnClickListener(new sc1((Object) this, (Object) peer, (byte) 26));
        if (z2) {
            b61 b61Var = new b61(this.H0, context, false);
            b61Var.setColor(wtb.w0(null, wtb.r7, false));
            b61Var.d.x(pl.o());
            b61Var.i(qf6.M0(2131748543, null), false, true);
            b61Var.setOnClickListener(new wo0(this, context, b61Var, j, (byte) 1));
            this.b.addView(b61Var, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, pl.M((z2 ? 52 : 0) + 72));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        F();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = ah7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new gf(this, (byte) 16));
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ca2(this, (byte) 15), this.H0);
        this.V1 = lfcVar;
        return lfcVar;
    }

    @Override // ly0
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        xz5 xz5Var = this.P1;
        if (xz5Var == null || (inputPeer = this.Q1) == null) {
            return;
        }
        xz5Var.a(inputPeer, this.R1, false, true);
    }

    @Override // mz0
    public final CharSequence E0() {
        return qf6.M0(2131744074, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ly0, mz0, w33] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ly0] */
    public w33(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, pw9 pw9Var, x73 x73Var) {
        int i2;
        TLRPC.Chat M0;
        w33 mz0Var = new mz0(context, null, false, false, x73Var);
        mz0Var.O1 = true;
        mz0Var.q1 = 0.126f;
        mz0Var.P1 = null;
        mz0Var.R1 = false;
        long m = vh3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = pw9Var != null && (m >= 0 || ((M0 = ah7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (pw9Var != null) {
            mz0Var.W1 = true;
            b61 b61Var = new b61(x73Var, context, true);
            b61Var.i(qf6.M0(2131748545, null), false, true);
            mz0Var.b.addView(b61Var, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            b61Var.setOnClickListener(new s91(mz0Var, pw9Var, b61Var));
            if (z) {
                b61 b61Var2 = new b61(x73Var, context, false);
                b61Var2.setColor(wtb.w0(null, wtb.r7, false));
                b61Var2.d.x(pl.o());
                b61Var2.i(qf6.M0(2131748543, null), false, true);
                mz0Var = this;
                b61Var2.setOnClickListener(new je(this, context, x73Var, i, b61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                mz0Var.b.addView(b61Var2, sye.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        mz0Var.j1.setItemAnimator(zd3Var);
        mc9 mc9Var = mz0Var.j1;
        int i3 = mz0Var.s0;
        if (mz0Var.W1) {
            i2 = pl.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        mc9Var.setPadding(i3, 0, i3, i2);
        mz0Var.F();
        mz0Var.R0();
        mz0Var.S1 = groupcallstreamrtmpurl.url;
        mz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mz0Var.T1);
        mz0Var.U1 = spannableStringBuilder;
        psb psbVar = new psb();
        psbVar.a |= 256;
        psbVar.b = 0;
        psbVar.c = spannableStringBuilder.length();
        mz0Var.U1.setSpan(new qsb(psbVar, 0), 0, mz0Var.U1.length(), 0);
        mz0Var.V1.O(false);
    }
}
