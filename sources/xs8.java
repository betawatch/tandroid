// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.SystemClock;
import android.util.StateSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xs8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        FirebaseMessaging firebaseMessaging;
        Task task;
        byte b = this.a;
        boolean z = false;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ((zs8) obj).b;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getMessagesController().w5(profileActivity.h1, 0, true, new bo2(profileActivity, true, b2));
                return;
            case 1:
                ((st8) obj).c();
                return;
            case 2:
                ((gu8) obj).a();
                return;
            case 3:
                ox6 ox6Var = (ox6) obj;
                ((ArrayList) ox6Var.h).add((fu8) ox6Var.f);
                ox6Var.b();
                return;
            case 4:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 5:
                ((vw8) obj).invalidate();
                return;
            case 6:
                ww8 ww8Var = (ww8) obj;
                if (ww8Var.getParent() instanceof a89) {
                    ((a89) ww8Var.getParent()).getOnItemClickListener().f(RecyclerView.U(ww8Var), ww8Var);
                    return;
                } else {
                    ww8Var.callOnClick();
                    return;
                }
            case 7:
                ((c3b) obj).f();
                return;
            case 8:
                int i = ProfileStoriesView.w0;
                pm.c4((ProfileStoriesView) obj);
                return;
            case 9:
                try {
                    ry8 ry8Var = ((qy8) obj).b;
                    if (ry8Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) ry8Var.getParent()).removeView(ry8Var);
                    }
                    ry8Var.U.run();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 10:
                yy8 yy8Var = (yy8) obj;
                yy8Var.a = true;
                int i2 = yhf.w0;
                int i3 = 0;
                boolean z2 = false;
                while (true) {
                    ArrayList arrayList = yda.v1;
                    if (i3 >= arrayList.size()) {
                        if (z2) {
                            return;
                        }
                        yy8Var.a = false;
                        yy8Var.a();
                        return;
                    }
                    xda xdaVar = (xda) arrayList.get(i3);
                    if (!xdaVar.c && SystemClock.elapsedRealtime() - xdaVar.e >= 120000) {
                        xdaVar.c = true;
                        ConnectionsManager.getInstance(i2).checkProxy(xdaVar.a, new vy8(xdaVar, b2));
                        z2 = true;
                    }
                    i3++;
                }
                break;
            case 11:
                b bVar = (b) obj;
                try {
                    yda.h = SystemClock.elapsedRealtime();
                    xi4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(xi4.c());
                    }
                    if (firebaseMessaging.d.s()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new of4(firebaseMessaging, taskCompletionSource, (byte) 13));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new r28(bVar, (byte) 19));
                    return;
                } catch (Throwable th) {
                    xc4.g(th, true);
                    return;
                }
            case 12:
                ((mv0) obj).a(Boolean.FALSE);
                return;
            case 13:
                jq7.f(((p29) obj).a).k(jq7.H1, new Object[0]);
                return;
            case 14:
                ((RLottieNative) obj).d();
                return;
            case 15:
                o59 o59Var = (o59) obj;
                o59Var.B0 = null;
                o59Var.g();
                n59 n59Var = o59Var.k0;
                if (n59Var != null) {
                    n59Var.D0();
                    return;
                }
                return;
            case 16:
                ((l59) obj).L.a.setVisibility(4);
                return;
            case 17:
                ((r69) obj).c.j3.O(true);
                return;
            case 18:
                ((q69) obj).a();
                return;
            case 19:
                u69 u69Var = (u69) ((dz0) obj).q;
                u69Var.U = System.currentTimeMillis();
                u69Var.V = 0L;
                u69Var.v0 = true;
                ((f8b) u69Var.a).a.N0.a(0L, true);
                u69Var.invalidate();
                return;
            case 20:
                ((xw1) obj).a();
                return;
            case 21:
                w69 w69Var = (w69) obj;
                aof aofVar = w69Var.n;
                if (aofVar != null) {
                    boolean c0 = aofVar.c0();
                    float S = w69Var.n.S() / w69Var.n.U();
                    float f = w69Var.s;
                    if (S < f) {
                        w69Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > w69Var.w || (w69Var.g0 && !c0 && w69Var.x && w69Var.n.S() >= w69Var.n.U() - 50)) {
                        w69Var.setPlaying(false);
                        if (z) {
                            pm.i3(w69Var.y, 16L);
                        }
                        if (w69Var.g0) {
                            w69Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (w69Var.g0) {
                    }
                }
                w69Var.invalidate();
                return;
            case 22:
                a89 a89Var = (a89) obj;
                a89Var.X1 = null;
                a89Var.W1 = null;
                km9 km9Var = a89Var.F1;
                if (km9Var != null) {
                    Drawable current = km9Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                km9 km9Var2 = a89Var.F1;
                if (km9Var2 == null || !km9Var2.isStateful()) {
                    return;
                }
                a89Var.F1.setState(StateSet.NOTHING);
                return;
            case 23:
                ((hb9) ((ci6) obj).b).H.a.L();
                return;
            case 24:
                ((zd9) obj).y0();
                return;
            case 25:
                ((qz4) obj).a(new oxa());
                return;
            case 26:
                ((pd9) obj).d.a(Boolean.TRUE);
                return;
            case 27:
                xjf xjfVar = ((xjf[]) obj)[0];
                if (xjfVar != null) {
                    xjfVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 28:
                pm.J3(((if9) obj).Y1.d);
                return;
            default:
                ((of9) obj).invalidate();
                return;
        }
    }
}
