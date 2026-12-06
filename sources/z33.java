// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z33 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new z33());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        usb usbVar = (usb) view;
        usbVar.c(yfcVar.m, yfcVar.o, !yfcVar.j);
        hxa hxaVar = usbVar.a;
        if (yfcVar.m instanceof SpannableStringBuilder) {
            hxaVar.setTextSize(1, 13.0f);
            hxaVar.setTranslationY(ul.M(2.0f));
            hxaVar.setTypeface(ul.p1("fonts/rmono.ttf"));
        }
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        usb usbVar = new usb(nvbVar, context, true);
        qwb.h(svb.d6, nvbVar, usbVar);
        Drawable mutate = context.getDrawable(R.drawable.msg_copy).mutate();
        qwb.x(usbVar, mutate, svb.L6, nvbVar, PorterDuff.Mode.MULTIPLY);
        usbVar.setImage(mutate);
        usbVar.setImageClickListener(new xc1(this, context, usbVar));
        return usbVar;
    }
}
