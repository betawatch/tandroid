// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zpa extends FrameLayout {
    public final upa a;
    public final View b;

    public zpa(Context context, wqb wqbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, dve.o(-1, -1));
        asb.h(brb.h5, wqbVar, view);
        upa upaVar = new upa(context, wqbVar);
        this.a = upaVar;
        addView(upaVar, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        asb.Z(this, getContext(), R.drawable.greydivider_top, brb.b7);
    }

    public void setCallBack(tpa tpaVar) {
        this.a.setCallback(tpaVar);
    }
}
