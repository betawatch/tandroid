// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x92 extends gg0 implements evb {
    public int E;
    public final ImageView s;
    public w92 w;
    public TLRPC.Chat x;
    public boolean y;

    public x92(Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.d.setTypeface(pl.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = lvb.w0(null, lvb.Mi, false);
        this.E = w0;
        imageView.setBackground(lvb.f0(w0, 1, -1));
        imageView.setImageResource(R.drawable.poll_remove);
        jwb.s(imageView, lvb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(ag6.M0(2131751555, null));
        boolean z = ag6.a0;
        addView(imageView, j0f.d(48, 50.0f, (z ? 3 : 5) | 17, z ? 3.0f : 0.0f, 0.0f, z ? 0.0f : 3.0f, 0.0f));
        this.d.setPadding(pl.M(ag6.a0 ? 24.0f : 0.0f), 0, pl.M(ag6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String M0;
        this.y = z;
        this.x = chat;
        pc0 pc0Var = this.b;
        pc0Var.p(chat);
        int M = pl.M(20.0f);
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M);
        bf0Var.g(chat, pc0Var);
        String str = chat.title;
        dg0 dg0Var = this.d;
        dg0Var.k(ux3.m(str, dg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ne2.V(chat);
        if (z) {
            if (i2 >= 1) {
                M0 = ag6.G(i2, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                M0 = ag6.M0(V ? 2131751347 : 2131754872, null);
            }
            setSubtitle(M0);
        } else {
            setSubtitle(ag6.G(i, V ? "BoostingChannelWillReceiveBoost" : "BoostingGroupWillReceiveBoost", new Object[0]));
        }
        jwb.W(this.e, lvb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new sc1((Object) this, (Object) chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override // gg0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }

    public void setChatDeleteListener(w92 w92Var) {
        this.w = w92Var;
    }

    @Override // evb
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.Mi, false);
            ImageView imageView = this.s;
            if (imageView == null || w0 == this.E) {
                return;
            }
            this.E = w0;
            lvb.F1(imageView.getBackground(), w0, true);
            imageView.invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
