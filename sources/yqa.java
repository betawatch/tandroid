// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yqa extends FrameLayout {
    public final uqa a;
    public final View b;

    public yqa(Context context, trb trbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, rwe.o(-1, -1));
        vsb.h(xrb.h5, trbVar, view);
        uqa uqaVar = new uqa(context, trbVar);
        this.a = uqaVar;
        addView(uqaVar, rwe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        vsb.Z(this, getContext(), R.drawable.greydivider_top, xrb.b7);
    }

    public void setCallBack(tqa tqaVar) {
        this.a.setCallback(tqaVar);
    }
}
