// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yc extends LinearLayout implements f38 {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final e b;
    public final h8c c;
    public final xc d;
    public int e;
    public boolean f;

    public yc(Context context, int i, e eVar, h8c h8cVar) {
        super(context);
        this.e = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = i;
        this.b = eVar;
        this.c = h8cVar;
        setOrientation(0);
        setGravity(16);
        xc xcVar = new xc(this, context);
        this.d = xcVar;
        xcVar.setOnClickListener(new j1(this, (byte) 7));
        anf.b(xcVar, 0.05f, 1.2f);
        addView(xcVar, mgf.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String M0;
        qc c = qc.c(this.a);
        TL_agent.settings settingsVar = c.d;
        int i = l8c.Fe;
        h8c h8cVar = this.c;
        int u0 = l8c.u0(i, h8cVar);
        String str = settingsVar == null ? null : !TextUtils.isEmpty(settingsVar.model_name) ? settingsVar.model_name : settingsVar.model;
        xc xcVar = this.d;
        TextView textView = xcVar.a;
        TextView textView2 = xcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = xo6.M0(2131754273, null);
        }
        textView.setText(str);
        xcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        switch (b) {
            case "expert":
                M0 = xo6.M0(2131754279, null);
                break;
            case "fast":
                M0 = xo6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = xo6.M0(2131754275, null);
                break;
            default:
                M0 = xo6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(l8c.q1(0.5f, u0));
        textView2.setVisibility((settingsVar == null || !settingsVar.effort_supported) ? 8 : 0);
        if (!this.f || xcVar.getBackground() != null) {
            this.f = true;
            int M = cn.M(13.0f);
            int q1 = l8c.q1(0.06f, l8c.u0(i, h8cVar));
            int q12 = l8c.q1(0.12f, u0);
            xcVar.setBackground(l8c.h0(M, M, M, M, q1, q12, q12));
        }
        xcVar.requestLayout();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fd fdVar;
        if (i == j38.g4) {
            a();
            e eVar = this.b;
            if (!(eVar instanceof yx1) || (fdVar = ((yx1) eVar).wc) == null) {
                return;
            }
            bd bdVar = fdVar.H;
            if (fdVar.c.e(fdVar)) {
                bdVar.c();
                bdVar.d(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).a(this, j38.g4);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
