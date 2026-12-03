// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wsa extends FrameLayout {
    public final ssa a;
    public final View b;

    public wsa(Context context, stb stbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, tye.o(-1, -1));
        vub.h(xtb.h5, stbVar, view);
        ssa ssaVar = new ssa(context, stbVar);
        this.a = ssaVar;
        addView(ssaVar, tye.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        vub.Z(this, getContext(), R.drawable.greydivider_top, xtb.b7);
    }

    public void setCallBack(rsa rsaVar) {
        this.a.setCallback(rsaVar);
    }
}
