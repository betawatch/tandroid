// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y53 extends e11 {
    public final r86 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public TLRPC.Peer X1;
    public TLRPC.InputPeer Y1;
    public final e Z1;
    public final long a2;

    public y53(e eVar, ArrayList arrayList, long j, r86 r86Var) {
        super(eVar, false);
        boolean z;
        String a0;
        TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = r86Var;
        boolean W = xg2.W(O0);
        this.V1 = W;
        this.X1 = (TLRPC.Peer) arrayList2.get(0);
        final byte b = 1;
        this.T1 = arrayList2.size() > 1;
        this.U1 = xg2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), hyg.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setText(W ? oo6.a0(null, null, 2131742900, new Object[0]) : oo6.a0(null, null, 2131742769, new Object[0]));
        hrd.X(textView, fqd.Bi, null);
        int M = an.M(8.0f);
        int i = fqd.xi;
        int v0 = fqd.v0(null, i, false);
        int i2 = fqd.X5;
        int p = fr2.p(fqd.v0(null, i2, false), q28.E1);
        f3a h0 = fqd.h0(M, M, M, M, v0, p, p);
        drd M2 = hrd.M(i);
        drd g = hrd.g(i2, q28.E1);
        textView.setBackground(h0);
        hrd.j(textView, h0, M2, g, null);
        this.b.addView(textView, hyg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        if (W) {
            z = false;
            a0 = oo6.a0(null, null, 2131742907, new Object[0]);
        } else {
            z = false;
            a0 = oo6.a0(null, null, 2131742786, new Object[0]);
        }
        textView2.setText(a0);
        textView2.setLetterSpacing(0.025f);
        hrd.X(textView2, i, null);
        int M3 = an.M(8.0f);
        int p2 = fr2.p(fqd.v0(null, i, z), q28.E1);
        f3a h02 = fqd.h0(M3, M3, M3, M3, 0, p2, p2);
        drd g2 = hrd.g(i, q28.E1);
        textView2.setBackground(h02);
        hrd.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, hyg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        final byte b2 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: w53
            public final /* synthetic */ y53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                y53 y53Var = this.b;
                switch (b3) {
                    case 0:
                        y53Var.Y1 = wp7.w1(y53Var.a).n1(hh7.F1(y53Var.X1));
                        y53Var.dismiss();
                        break;
                    default:
                        y53Var.Y1 = wp7.w1(y53Var.a).n1(hh7.F1(y53Var.X1));
                        y53Var.W1 = true;
                        y53Var.dismiss();
                        break;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: w53
            public final /* synthetic */ y53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                y53 y53Var = this.b;
                switch (b3) {
                    case 0:
                        y53Var.Y1 = wp7.w1(y53Var.a).n1(hh7.F1(y53Var.X1));
                        y53Var.dismiss();
                        break;
                    default:
                        y53Var.Y1 = wp7.w1(y53Var.a).n1(hh7.F1(y53Var.X1));
                        y53Var.W1 = true;
                        y53Var.dismiss();
                        break;
                }
            }
        });
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override // d01
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.Y1;
        if (inputPeer != null) {
            this.R1.a(inputPeer, this.S1.size() > 1, this.W1, false);
        }
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        return new x53(this);
    }

    @Override // e11
    public final CharSequence F0() {
        return this.V1 ? oo6.M0(2131744356, null) : oo6.M0(2131744353, null);
    }
}
