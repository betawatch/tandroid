// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ybb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ybb(kqb kqbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
        addView(textView, que.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        nrb.X(textView2, pqb.q5, kqbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, que.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
