// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wf4 extends nz0 {
    public int R1;
    public final xc7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public d83 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public wf4(e eVar, xc7 xc7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = xc7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(eve.v0(null, eve.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.Bi, null);
        textView.setTypeface(pm.o());
        textView.setBackground(wue.f(eve.xi, 8.0f));
        textView.setText(md6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new af3(this, (byte) 13));
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, f2i.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, xc7 xc7Var, sh4 sh4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        m4e m4eVar = new m4e();
        vyb vybVar = new vyb();
        m4eVar.chatlist = vybVar;
        vybVar.filter_id = xc7Var.a;
        eVar.getConnectionsManager().sendRequest(m4eVar, new iu0((Object) eVar, (Object) xc7Var, (Object) sh4Var, currentTimeMillis, (byte) 1));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        d83 d83Var = new d83(this, (byte) 4);
        this.V1 = d83Var;
        return d83Var;
    }

    @Override // nz0
    public final CharSequence F0() {
        return V0(null);
    }

    @Override // nz0
    public final void L0(gla glaVar) {
        a89 a89Var = this.m1;
        a89Var.setOverScrollMode(2);
        a89Var.setOnItemClickListener(new t(this, (byte) 29));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        a89Var.setItemAnimator(wb3Var);
    }

    public final void U0() {
        xc7 xc7Var;
        e eVar;
        ArrayList<r2c> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            xc7Var = this.S1;
            int size = xc7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) xc7Var.h.get(i)).longValue();
            if (longValue < 0 && fg4.r0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new gf4(xc7Var, null));
            return;
        }
        k4e k4eVar = new k4e();
        vyb vybVar = new vyb();
        k4eVar.chatlist = vybVar;
        vybVar.filter_id = xc7Var.a;
        k4eVar.peers = arrayList;
        k4eVar.title = "";
        eVar.getConnectionsManager().sendRequest(k4eVar, new jg(this, (byte) 25));
    }

    public final CharSequence V0(coa coaVar) {
        Object obj;
        xc7 xc7Var = this.S1;
        if (xc7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = coaVar == null ? null : coaVar.getPaint().getFontMetricsInt();
            obj = n57.Q5(lw3.m(new SpannableStringBuilder(xc7Var.b), fontMetricsInt, false, null, 0), xc7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return md6.V(null, null, 2131750561, obj);
    }

    public final void X0() {
        ArrayList arrayList = this.T1;
        this.W1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.m1.setPadding(pm.M(6.0f), 0, pm.M(6.0f), arrayList.isEmpty() ? pm.M(68.0f) : 0);
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ag4 ag4Var = new ag4(0, false);
        ag4Var.d = null;
        arrayList2.add(ag4Var);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(ag4.d(null));
            arrayList2.add(new ag4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                hvb hvbVar = (hvb) arrayList3.get(i);
                ag4 ag4Var2 = new ag4(7, false);
                ag4Var2.m = hvbVar;
                arrayList2.add(ag4Var2);
            }
        }
        d83 d83Var = this.V1;
        if (d83Var != null) {
            if (z) {
                d83Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override // ny0
    public final void m0() {
        int v0;
        super.m0();
        try {
            if (this.I0 != this.R1 || (v0 = eve.v0(null, eve.b5, false)) == this.I0) {
                return;
            }
            E(v0);
            this.R1 = this.I0;
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
