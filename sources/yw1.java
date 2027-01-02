// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yw1 extends c7a {
    public final /* synthetic */ ChatActivityEnterView I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw1(ChatActivityEnterView chatActivityEnterView, final Context context, final ku1 ku1Var, rd7 rd7Var, final boolean z, ylc ylcVar, ohd ohdVar, final eg egVar, ave aveVar) {
        super(context);
        this.I = chatActivityEnterView;
        this.b = true;
        this.c = (short) 150;
        this.f = -1L;
        this.j = new ep((int[]) null);
        e();
        this.A = new ArrayList();
        this.H = new ArrayList();
        this.s = ylcVar;
        this.t = ohdVar;
        ks5 ks5Var = new ks5((byte) 27, context, this);
        this.u = ks5Var;
        ks5Var.setLayoutParams(f2i.c(-2.0f, -2));
        setContentView(ks5Var);
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(null);
        Drawable mutate = context.getDrawable(R.drawable.popup_fixed_alert4).mutate();
        fwe.x(ks5Var, mutate, eve.A8, aveVar, PorterDuff.Mode.MULTIPLY);
        ks5Var.setBackground(mutate);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        ks5Var.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        int width = (int) ((ku1Var == null ? pm.q.x : ku1Var.q1.getWidth()) * 0.75f);
        y6a y6aVar = new y6a(context, width, pm.M(450.0f));
        this.p = y6aVar;
        y6aVar.setOrientation(1);
        TextView textView = new TextView(context);
        this.q = textView;
        fwe.X(textView, eve.g5, aveVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131745123, null));
        textView.setTypeface(pm.o(), 1);
        int M = pm.M(18.0f);
        textView.setPadding(M, pm.M(12.0f), M, pm.M(12.0f));
        y6aVar.addView(textView);
        FrameLayout frameLayout = new FrameLayout(context);
        final ArrayList<luc> arrayList = ohdVar.peers;
        a89 a89Var = new a89(context, null);
        this.w = a89Var;
        h66 h66Var = new h66();
        this.x = h66Var;
        a89Var.setLayoutManager(h66Var);
        a89Var.setAdapter(new z6a(aveVar, arrayList, rd7Var, width, ylcVar));
        a89Var.l(new d67(this, (byte) 28));
        a89Var.setOnItemClickListener(new o79(arrayList, context, ku1Var, z, egVar) { // from class: x6a
            public final /* synthetic */ List b;
            public final /* synthetic */ Context c;
            public final /* synthetic */ ku1 d;
            public final /* synthetic */ eg e;

            {
                this.e = egVar;
            }

            @Override // o79
            public final void f(int i, View view) {
                yw1.this.k(this.b, this.c, this.d, this.e, view, i);
            }
        });
        a89Var.setOverScrollMode(2);
        frameLayout.addView(a89Var);
        View view = new View(context);
        this.v = view;
        Drawable drawable = context.getDrawable(R.drawable.header_shadow);
        drawable.setAlpha(jq7.i2);
        view.setBackground(drawable);
        view.setAlpha(0.0f);
        frameLayout.addView(view, f2i.c(4.0f, -1));
        y6aVar.addView(frameLayout, f2i.c(-2.0f, -1));
        ks5Var.addView(y6aVar);
    }

    @Override // c7a, o8, android.widget.PopupWindow
    public final void dismiss() {
        ArrayList arrayList = this.A;
        ChatActivityEnterView chatActivityEnterView = this.I;
        if (chatActivityEnterView.u0 != this) {
            super.dismiss();
            return;
        }
        chatActivityEnterView.u0 = null;
        int i = 0;
        if (!this.r) {
            l(new eoa[0]);
            chatActivityEnterView.t0.a(true, true, 0.0f);
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eoa) obj).d();
        }
        arrayList.clear();
        super.dismiss();
    }
}
