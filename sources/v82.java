// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v82 extends ah0 implements tue {
    public int H;
    public final ImageView s;
    public u82 w;
    public iqb x;
    public boolean y;

    public v82(Context context, wue wueVar) {
        super(context, wueVar);
        this.d.setTypeface(pm.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int v0 = ave.v0(null, ave.Ei, false);
        this.H = v0;
        imageView.setBackground(ave.d0(v0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        bwe.s(imageView, ave.g6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(rf6.M0(2131751521, null));
        boolean z = rf6.a0;
        addView(imageView, g2i.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(pm.M(rf6.a0 ? 24.0f : 0.0f), 0, pm.M(rf6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(iqb iqbVar, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = iqbVar;
        nd0 nd0Var = this.b;
        nd0Var.o(iqbVar);
        int M = pm.M(20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(iqbVar, nd0Var);
        String str = iqbVar.title;
        yg0 yg0Var = this.d;
        yg0Var.k(wx3.m(str, yg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = gd2.V(iqbVar);
        if (z) {
            if (i2 >= 1) {
                M0 = rf6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = rf6.M0(V ? 2131751313 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(rf6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        bwe.W(this.e, ave.l5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new sc1((Object) this, (Object) iqbVar, (byte) 13));
    }

    public iqb getChat() {
        return this.x;
    }

    @Override // ah0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(u82 u82Var) {
        this.w = u82Var;
    }

    @Override // tue
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.Ei, false);
            ImageView imageView = this.s;
            if (imageView == null || v0 == this.H) {
                return;
            }
            this.H = v0;
            ave.G1(imageView.getBackground(), v0, true);
            imageView.invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
