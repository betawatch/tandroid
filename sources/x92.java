// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class x92 extends fg0 implements ptb {
    public int E;
    public final ImageView s;
    public w92 w;
    public TLRPC.Chat x;
    public boolean y;

    public x92(Context context, stb stbVar) {
        super(context, stbVar);
        this.d.setTypeface(ol.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = xtb.w0(null, xtb.Mi, false);
        this.E = w0;
        imageView.setBackground(xtb.f0(w0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        vub.s(imageView, xtb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(pf6.M0(2131751555, null));
        boolean z = pf6.a0;
        addView(imageView, tye.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(ol.M(pf6.a0 ? 24.0f : 0.0f), 0, ol.M(pf6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        oc0 oc0Var = this.b;
        oc0Var.p(chat);
        int M = ol.M(20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(chat, oc0Var);
        String str = chat.title;
        cg0 cg0Var = this.d;
        cg0Var.k(sx3.m(str, cg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ne2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = pf6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = pf6.M0(V ? 2131751347 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(pf6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        vub.W(this.e, xtb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new rc1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // fg0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(w92 w92Var) {
        this.w = w92Var;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            int w0 = xtb.w0(null, xtb.Mi, false);
            ImageView imageView = this.s;
            if (imageView == null || w0 == this.E) {
                return;
            }
            this.E = w0;
            xtb.F1(imageView.getBackground(), w0, true);
            imageView.invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
