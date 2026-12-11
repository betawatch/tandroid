// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w67 extends LinearLayout implements bwb {
    public ShapeDrawable a;
    public final ewb b;
    public final lf0 c;
    public final zc0 d;
    public final TextView e;
    public final TextView f;

    public w67(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.d = new zc0((ewb) null);
        this.b = ewbVar;
        setOrientation(0);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(28.0f));
        addView(lf0Var, b1f.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = jwb.G6;
        hxb.X(textView, i, ewbVar);
        linearLayout.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        hxb.Y(textView2, z ? hxb.K(0.5f, i) : hxb.M(jwb.z6), ewbVar);
        linearLayout.addView(textView2, b1f.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        lf0 lf0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = jwb.b0(am.M(28.0f), jwb.w0(jwb.Di, this.b));
            this.a = b0;
            zo2 zo2Var = new zo2(b0, getContext().getResources().getDrawable(R.drawable.menu_hashtag).mutate());
            zo2Var.s = am.M(-0.66f);
            zo2Var.w = 0;
            int M = am.M(20.0f);
            int M2 = am.M(20.0f);
            zo2Var.e = M;
            zo2Var.f = M2;
            lf0Var.setImageDrawable(zo2Var);
            textView2.setText(jh6.a0(null, null, 2131749074, str));
            textView.setText(jh6.M0(2131749075, null));
            return;
        }
        zc0 zc0Var = this.d;
        zc0Var.p(chat);
        lf0Var.g(chat, zc0Var);
        StringBuilder l = j10.l(str, "@");
        l.append(ve2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.a0(null, null, 2131749072, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        wi4 wi4Var = new wi4(8);
        wi4Var.f = jwb.x0(null, jwb.Ak, false);
        wi4Var.n = false;
        spannableStringBuilder.setSpan(wi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(jh6.M0(2131749073, null));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                jwb.C1(jwb.w0(jwb.Di, this.b), shapeDrawable);
                lf0 lf0Var = this.c;
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
