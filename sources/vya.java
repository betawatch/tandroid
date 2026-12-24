// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vya extends FrameLayout {
    public final rya a;
    public final View b;

    public vya(Context context, k0c k0cVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, n6f.o(-1, -1));
        r1c.h(p0c.b5, k0cVar, view);
        rya ryaVar = new rya(context, k0cVar);
        this.a = ryaVar;
        addView(ryaVar, n6f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        r1c.Z(this, getContext(), R.drawable.greydivider_top, p0c.V6);
    }

    public void setCallBack(qya qyaVar) {
        this.a.setCallback(qyaVar);
    }
}
