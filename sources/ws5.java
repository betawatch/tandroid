// default package

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ws5 implements wy {
    public final Context a;
    public final ky3 b;
    public final k93 c;
    public final vy d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public q2a g;
    public byte h;
    public volatile byte i;

    public ws5(Context context, ky3 ky3Var, vy vyVar, k93 k93Var, boolean z) {
        wyh.q(ky3Var.d != -9223372036854775807L);
        wyh.q(ky3Var.e != -2147483647);
        this.a = context;
        this.b = ky3Var;
        this.d = vyVar;
        this.c = k93Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final et4 et4Var) {
        try {
            q2a q2aVar = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (q2aVar == null) {
                this.g = this.d.d(et4Var);
                this.f.schedule(new Runnable(this) { // from class: us5
                    public final /* synthetic */ ws5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        et4 et4Var2 = et4Var;
                        Bitmap bitmap2 = bitmap;
                        ws5 ws5Var = this.b;
                        switch (b2) {
                            case 0:
                                ws5Var.a(bitmap2, et4Var2);
                                break;
                            default:
                                ws5Var.a(bitmap2, et4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int e = q2aVar.e(bitmap, new kv2(r6.e, 0, this.b.d));
            final byte b2 = 1;
            if (e == 1) {
                this.i = (byte) 100;
                this.g.f();
            } else if (e == 2) {
                this.f.schedule(new Runnable(this) { // from class: us5
                    public final /* synthetic */ ws5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        et4 et4Var2 = et4Var;
                        Bitmap bitmap2 = bitmap;
                        ws5 ws5Var = this.b;
                        switch (b22) {
                            case 0:
                                ws5Var.a(bitmap2, et4Var2);
                                break;
                            default:
                                ws5Var.a(bitmap2, et4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
            } else {
                if (e != 3) {
                    throw new IllegalStateException();
                }
                this.i = (byte) 100;
            }
        } catch (cb4 e2) {
            this.d.a(e2);
        } catch (RuntimeException e3) {
            this.d.a(cb4.a(1000, e3));
        }
    }

    @Override // wy
    public final int b(i50 i50Var) {
        if (this.h == 2) {
            i50Var.a = this.i;
        }
        return this.h;
    }

    @Override // wy
    public final jv5 e() {
        return lj9.h;
    }

    @Override // wy
    public final void release() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0074, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007b, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 34) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r3.equals("image/heif") == false) goto L27;
     */
    @Override // wy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        we6 b;
        char c = 2;
        this.h = (byte) 2;
        ky3 ky3Var = this.b;
        long j = ky3Var.d;
        vy vyVar = this.d;
        vyVar.f(j);
        boolean z = true;
        vyVar.c(1);
        u07 u07Var = ky3Var.a;
        String a = l4i.a(this.a, u07Var);
        byte b2 = 0;
        if (a != null) {
            String str = lbf.a;
            switch (a.hashCode()) {
                case -1487656890:
                    if (a.equals("image/avif")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1487464693:
                    if (a.equals("image/heic")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1487464690:
                    break;
                case -1487394660:
                    if (a.equals("image/jpeg")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1487018032:
                    if (a.equals("image/webp")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -879272239:
                    if (a.equals("image/bmp")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -879258763:
                    if (a.equals("image/png")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    break;
                case 1:
                case 2:
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                p07 p07Var = u07Var.b;
                p07Var.getClass();
                b = this.c.a(p07Var.a);
                b.b(new ay4(b, new vs5(this), b2), this.f);
            }
        }
        b = uph.b(u88.d("Attempted to load a Bitmap from unsupported MIME type: " + a));
        b.b(new ay4(b, new vs5(this), b2), this.f);
    }
}
