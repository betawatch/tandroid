// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class wy8 extends yx0 {
    public long h1;

    public wy8(Context context, long j, TL_stars.SavedStarGift savedStarGift, atb atbVar, nhc nhcVar) {
        super(1, atbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = v5f.b(context, 20.0f, etb.G6, true, atbVar);
        b.setText(ue6.M0(2131749819, null));
        linearLayout.addView(b, vxe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = v5f.b(context, 14.0f, etb.y6, false, atbVar);
        b2.setText(ue6.M0(2131749820, null));
        linearLayout.addView(b2, vxe.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o51 o51Var = new o51(atbVar, context, true);
        a2b D = j2b.v(this.a, false).D(j, true);
        vy8 vy8Var = new vy8(context, this.a, 0, false, new td7(this, D, (byte) 9), new wc8(this, o51Var, (byte) 16), null, atbVar);
        vy8Var.setSpanCount(3);
        vy8Var.setOverScrollMode(2);
        vy8Var.setScrollEnabled(false);
        linearLayout.addView(vy8Var, vxe.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o51Var.i(ue6.M0(2131749821, null), false, true);
        linearLayout.addView(o51Var, vxe.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o51Var.setEnabled(false);
        o51Var.setOnClickListener(new bg((Object) this, (Object) D, (Object) savedStarGift, (Object) nhcVar, (byte) 15));
        this.N = linearLayout;
    }
}
