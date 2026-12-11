// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class wjb {
    public float b;
    public ima d;
    public ImageReceiver e;
    public fd8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ujb b(jma jmaVar) {
        if (jmaVar == null) {
            return null;
        }
        lf0 imageView = jmaVar.getImageView();
        ujb ujbVar = new ujb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ujbVar.c;
        rectF.set(f, f2, width, height);
        ujbVar.d = new ima(imageView.getContext(), null, false, R.drawable.large_repost_story, jmaVar.E);
        ujbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ujbVar;
    }

    public static vjb c(xi3 xi3Var) {
        if (xi3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = xi3Var.r;
        if (xi3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        vjb vjbVar = new vjb(xi3Var, f / 2.0f);
        float[] fArr = new float[2];
        xi3Var.getRootView().getLocationOnScreen(new int[2]);
        am.s1(xi3Var, (ViewGroup) xi3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = vjbVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        vjbVar.e = imageReceiver;
        vjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return vjbVar;
    }

    public static ujb d(ukb ukbVar) {
        zd8 currentPeerView;
        fd8 fd8Var;
        if (ukbVar == null) {
            return null;
        }
        ujb ujbVar = new ujb(ukbVar, (byte) 1);
        kkb kkbVar = ukbVar.o0;
        if (kkbVar == null || (currentPeerView = kkbVar.getCurrentPeerView()) == null || (fd8Var = currentPeerView.C0) == null) {
            return null;
        }
        ikb ikbVar = ukbVar.s;
        float x = ikbVar == null ? 0.0f : ikbVar.getX();
        ikb ikbVar2 = ukbVar.s;
        float y = ikbVar2 != null ? ikbVar2.getY() : 0.0f;
        ujbVar.c.set(fd8Var.getX() + currentPeerView.getX() + ukbVar.Y + x + ukbVar.w.getLeft(), fd8Var.getY() + currentPeerView.getY() + ukbVar.X + y + ukbVar.w.getTop(), (((x + ukbVar.Y) + ukbVar.w.getRight()) - (ukbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - fd8Var.getRight()), (((y + ukbVar.X) + ukbVar.w.getBottom()) - (ukbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - fd8Var.getBottom()));
        ujbVar.a = true;
        ujbVar.b = am.M(8.0f);
        zd8 w = ukbVar.w();
        if (w != null) {
            ujbVar.f = w.C0;
        }
        return ujbVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
