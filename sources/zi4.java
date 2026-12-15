// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zi4 extends wz0 {
    public int O1;
    public final qi7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public yi4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public zi4(e eVar, qi7 qi7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = qi7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        H(cyb.v0(null, cyb.b5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, cyb.Bi, null);
        textView.setTypeface(bm.o());
        textView.setBackground(uxb.f(cyb.xi, 8.0f));
        textView.setText(hi6.M0(2131750600, null));
        textView.setGravity(17);
        textView.setOnClickListener(new vh3(this, (byte) 12));
        FrameLayout.LayoutParams d = h3f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, h3f.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, qi7 qi7Var, vy3 vy3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = qi7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ou0((Object) eVar, (Object) qi7Var, (Object) vy3Var, currentTimeMillis, (byte) 1));
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        yi4 yi4Var = new yi4(this);
        this.S1 = yi4Var;
        return yi4Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return U0(null);
    }

    @Override // wz0
    public final void K0(mwa mwaVar) {
        dg9 dg9Var = this.j1;
        dg9Var.setOverScrollMode(2);
        dg9Var.setOnItemClickListener(new u(this, (byte) 28));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        dg9Var.setItemAnimator(ve3Var);
    }

    public final void T0() {
        qi7 qi7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            qi7Var = this.P1;
            int size = qi7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) qi7Var.h.get(i)).longValue();
            if (longValue < 0 && mj4.k0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new ji4(qi7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = qi7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new tf(this, (byte) 27));
    }

    public final CharSequence U0(kza kzaVar) {
        Object obj;
        qi7 qi7Var = this.P1;
        if (qi7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = kzaVar == null ? null : kzaVar.getPaint().getFontMetricsInt();
            obj = ab7.E5(qy3.m(new SpannableStringBuilder(qi7Var.b), fontMetricsInt, false, null, 0), qi7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return hi6.V(null, null, 2131750597, obj);
    }

    public final void W0() {
        ArrayList arrayList = this.Q1;
        this.T1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), arrayList.isEmpty() ? bm.M(68.0f) : 0);
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.U1;
        arrayList.clear();
        ArrayList arrayList2 = this.V1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        dj4 dj4Var = new dj4(0, false);
        dj4Var.d = null;
        arrayList2.add(dj4Var);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(dj4.d(null));
            arrayList2.add(new dj4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                dj4 dj4Var2 = new dj4(7, false);
                dj4Var2.m = tL_exportedChatlistInvite;
                arrayList2.add(dj4Var2);
            }
        }
        yi4 yi4Var = this.S1;
        if (yi4Var != null) {
            if (z) {
                yi4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override // vy0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 != this.O1 || (v0 = cyb.v0(null, cyb.b5, false)) == this.F0) {
                return;
            }
            H(v0);
            this.O1 = this.F0;
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
