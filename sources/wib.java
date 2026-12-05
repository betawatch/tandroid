// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class wib {
    public float b;
    public hla d;
    public ImageReceiver e;
    public dc8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static uib b(ila ilaVar) {
        if (ilaVar == null) {
            return null;
        }
        bf0 imageView = ilaVar.getImageView();
        uib uibVar = new uib(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float f = i;
        float f2 = iArr[1];
        float width = imageView.getWidth() + i;
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = uibVar.c;
        rectF.set(f, f2, width, height);
        uibVar.d = new hla(imageView.getContext(), null, false, R.drawable.large_repost_story, ilaVar.E);
        uibVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return uibVar;
    }

    public static vib c(mi3 mi3Var) {
        if (mi3Var == null) {
            return null;
        }
        ImageReceiver imageReceiver = mi3Var.r;
        if (mi3Var.getRootView() == null) {
            return null;
        }
        float f = imageReceiver.N0;
        vib vibVar = new vib(mi3Var, f / 2.0f);
        float[] fArr = new float[2];
        mi3Var.getRootView().getLocationOnScreen(new int[2]);
        pl.r1(mi3Var, (ViewGroup) mi3Var.getRootView(), fArr);
        float f2 = r5[0] + fArr[0] + imageReceiver.L0;
        float f3 = r5[1] + fArr[1] + imageReceiver.M0;
        RectF rectF = vibVar.c;
        rectF.set(f2, f3, f2 + f, f + f3);
        vibVar.e = imageReceiver;
        vibVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return vibVar;
    }

    public static uib d(ujb ujbVar) {
        wc8 currentPeerView;
        dc8 dc8Var;
        if (ujbVar == null) {
            return null;
        }
        uib uibVar = new uib(ujbVar, (byte) 1);
        kjb kjbVar = ujbVar.o0;
        if (kjbVar == null || (currentPeerView = kjbVar.getCurrentPeerView()) == null || (dc8Var = currentPeerView.W0) == null) {
            return null;
        }
        ijb ijbVar = ujbVar.s;
        float x = ijbVar == null ? 0.0f : ijbVar.getX();
        ijb ijbVar2 = ujbVar.s;
        float y = ijbVar2 != null ? ijbVar2.getY() : 0.0f;
        uibVar.c.set(dc8Var.getX() + currentPeerView.getX() + ujbVar.Y + x + ujbVar.w.getLeft(), dc8Var.getY() + currentPeerView.getY() + ujbVar.X + y + ujbVar.w.getTop(), (((x + ujbVar.Y) + ujbVar.w.getRight()) - (ujbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - dc8Var.getRight()), (((y + ujbVar.X) + ujbVar.w.getBottom()) - (ujbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - dc8Var.getBottom()));
        uibVar.a = true;
        uibVar.b = pl.M(8.0f);
        wc8 x2 = ujbVar.x();
        if (x2 != null) {
            uibVar.f = x2.W0;
        }
        return uibVar;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}
