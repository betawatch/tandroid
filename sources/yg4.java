// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yg4 extends zy0 {
    public int O1;
    public final lf7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public xg4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public yg4(e eVar, lf7 lf7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = lf7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        H(ctb.w0(null, ctb.h5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        aub.X(textView, ctb.Ji, null);
        textView.setTypeface(gl.o());
        textView.setBackground(usb.f(ctb.Fi, 8.0f));
        textView.setText(ve6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new ri3(this, (byte) 11));
        FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, uxe.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, lf7 lf7Var, px3 px3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new rt0((Object) eVar, (Object) lf7Var, (Object) px3Var, currentTimeMillis, (byte) 1));
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        xg4 xg4Var = new xg4(this);
        this.S1 = xg4Var;
        return xg4Var;
    }

    @Override // zy0
    public final CharSequence E0() {
        return U0(null);
    }

    @Override // zy0
    public final void K0(vra vraVar) {
        tb9 tb9Var = this.j1;
        tb9Var.setOverScrollMode(2);
        tb9Var.setOnItemClickListener(new u(this, (byte) 28));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        tb9Var.setItemAnimator(fd3Var);
    }

    public final void T0() {
        lf7 lf7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            lf7Var = this.P1;
            int size = lf7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) lf7Var.h.get(i)).longValue();
            if (longValue < 0 && mh4.i0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new ig4(lf7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new xe(this, (byte) 27));
    }

    public final CharSequence U0(rua ruaVar) {
        Object obj;
        lf7 lf7Var = this.P1;
        if (lf7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = ruaVar == null ? null : ruaVar.getPaint().getFontMetricsInt();
            obj = a87.A5(zw3.m(new SpannableStringBuilder(lf7Var.b), fontMetricsInt, false, null, 0), lf7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return ve6.V(null, null, 2131750595, obj);
    }

    public final void W0() {
        ArrayList arrayList = this.Q1;
        this.T1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.j1.setPadding(gl.M(6.0f), 0, gl.M(6.0f), arrayList.isEmpty() ? gl.M(68.0f) : 0);
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.U1;
        arrayList.clear();
        ArrayList arrayList2 = this.V1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ch4 ch4Var = new ch4(0, false);
        ch4Var.d = null;
        arrayList2.add(ch4Var);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(ch4.d(null));
            arrayList2.add(new ch4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                ch4 ch4Var2 = new ch4(7, false);
                ch4Var2.m = tL_exportedChatlistInvite;
                arrayList2.add(ch4Var2);
            }
        }
        xg4 xg4Var = this.S1;
        if (xg4Var != null) {
            if (z) {
                xg4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override // yx0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 != this.O1 || (w0 = ctb.w0(null, ctb.h5, false)) == this.F0) {
                return;
            }
            H(w0);
            this.O1 = this.F0;
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
