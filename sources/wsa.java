// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
