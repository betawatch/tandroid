// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wc extends LinearLayout implements fq7 {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final e b;
    public final ave c;
    public final vc d;
    public int e;
    public boolean f;

    public wc(Context context, int i, e eVar, ave aveVar) {
        super(context);
        this.e = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = i;
        this.b = eVar;
        this.c = aveVar;
        setOrientation(0);
        setGravity(16);
        vc vcVar = new vc(this, context);
        this.d = vcVar;
        vcVar.setOnClickListener(new j1(this, (byte) 7));
        bai.b(vcVar, 0.05f, 1.2f);
        addView(vcVar, f2i.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String M0;
        oc c = oc.c(this.a);
        dgd dgdVar = (dgd) c.h;
        int i = eve.Fe;
        ave aveVar = this.c;
        int u0 = eve.u0(i, aveVar);
        String str = dgdVar == null ? null : !TextUtils.isEmpty(dgdVar.model_name) ? dgdVar.model_name : dgdVar.model;
        vc vcVar = this.d;
        TextView textView = vcVar.a;
        TextView textView2 = vcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = md6.M0(2131754273, null);
        }
        textView.setText(str);
        vcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        switch (b) {
            case "expert":
                M0 = md6.M0(2131754279, null);
                break;
            case "fast":
                M0 = md6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = md6.M0(2131754275, null);
                break;
            default:
                M0 = md6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(eve.q1(0.5f, u0));
        textView2.setVisibility((dgdVar == null || !dgdVar.effort_supported) ? 8 : 0);
        if (!this.f || vcVar.getBackground() != null) {
            this.f = true;
            int M = pm.M(13.0f);
            int q1 = eve.q1(0.06f, eve.u0(i, aveVar));
            int q12 = eve.q1(0.12f, u0);
            vcVar.setBackground(eve.h0(M, M, M, M, q1, q12, q12));
        }
        vcVar.requestLayout();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd ddVar;
        if (i == jq7.g4) {
            a();
            e eVar = this.b;
            if (!(eVar instanceof ku1) || (ddVar = ((ku1) eVar).xc) == null) {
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
        jq7.f(this.a).a(this, jq7.g4);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.a).n(this, jq7.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
