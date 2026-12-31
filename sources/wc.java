// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wc extends LinearLayout implements ss7 {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final e b;
    public final wue c;
    public final vc d;
    public int e;
    public boolean f;

    public wc(Context context, int i, e eVar, wue wueVar) {
        super(context);
        this.e = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = i;
        this.b = eVar;
        this.c = wueVar;
        setOrientation(0);
        setGravity(16);
        vc vcVar = new vc(this, context);
        this.d = vcVar;
        vcVar.setOnClickListener(new j1(this, (byte) 7));
        u8i.b(vcVar, 0.05f, 1.2f);
        addView(vcVar, g2i.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String M0;
        oc c = oc.c(this.a);
        agd agdVar = (agd) c.h;
        int i = ave.Fe;
        wue wueVar = this.c;
        int u0 = ave.u0(i, wueVar);
        String str = agdVar == null ? null : !TextUtils.isEmpty(agdVar.model_name) ? agdVar.model_name : agdVar.model;
        vc vcVar = this.d;
        TextView textView = vcVar.a;
        TextView textView2 = vcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = rf6.M0(2131754273, null);
        }
        textView.setText(str);
        vcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        switch (b) {
            case "expert":
                M0 = rf6.M0(2131754279, null);
                break;
            case "fast":
                M0 = rf6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = rf6.M0(2131754275, null);
                break;
            default:
                M0 = rf6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(ave.q1(0.5f, u0));
        textView2.setVisibility((agdVar == null || !agdVar.effort_supported) ? 8 : 0);
        if (!this.f || vcVar.getBackground() != null) {
            this.f = true;
            int M = pm.M(13.0f);
            int q1 = ave.q1(0.06f, ave.u0(i, wueVar));
            int q12 = ave.q1(0.12f, u0);
            vcVar.setBackground(ave.h0(M, M, M, M, q1, q12, q12));
        }
        vcVar.requestLayout();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd ddVar;
        if (i == ws7.g4) {
            a();
            e eVar = this.b;
            if (!(eVar instanceof wu1) || (ddVar = ((wu1) eVar).xc) == null) {
                return;
            }
            zc zcVar = ddVar.H;
            if (ddVar.c.g(ddVar)) {
                zcVar.c();
                zcVar.d(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).a(this, ws7.g4);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
