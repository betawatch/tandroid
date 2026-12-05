// default package

import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zi2 extends jg9 {
    public final kg9 a;
    public final vga b;
    public final ne1 c;
    public fj2 d;
    public int e;
    public int f;
    public int g;
    public int h;

    public zi2(ne1 ne1Var, vga vgaVar, kg9 kg9Var) {
        this.c = ne1Var;
        this.b = vgaVar;
        this.a = kg9Var;
    }

    @Override // jg9
    public final void a() {
        Log.d("CAST_CLIENT", "onAdBreakStatusUpdated " + this.c.a());
    }

    @Override // jg9
    public final void b(MediaError mediaError) {
        StringBuilder sb = new StringBuilder("onMediaError ");
        sb.append(this.c.a());
        sb.append(" ");
        Integer num = mediaError.c;
        sb.append(num);
        sb.append(" ");
        sb.append(mediaError.b);
        Log.d("CAST_CLIENT", sb.toString());
        this.e = num != null ? num.intValue() : -1;
    }

    @Override // jg9
    public final void c() {
        Log.d("CAST_CLIENT", "onMetadataUpdated " + this.c.a());
    }

    @Override // jg9
    public final void d() {
        Log.d("CAST_CLIENT", "onPreloadStatusUpdated " + this.c.a());
    }

    @Override // jg9
    public final void e() {
        Log.d("CAST_CLIENT", "onQueueStatusUpdated " + this.c.a());
    }

    @Override // jg9
    public final void f() {
        Log.d("CAST_CLIENT", "onSendingRemoteMediaRequest " + this.c.a());
    }

    @Override // jg9
    public final void g() {
        Log.d("CAST_CLIENT", "onStatusUpdated " + this.c.a());
        int b = this.a.b();
        if (b != this.f) {
            Log.d("CAST_CLIENT", "idleReason " + b);
            this.f = b;
            if (b == 2) {
                this.b.b(true);
                return;
            }
            if (b == 4) {
                int i = this.e;
                if (i == 104) {
                    q(true);
                } else if (i == 102) {
                    q(false);
                }
            }
        }
    }

    public final void p() {
        this.e = -1;
        if (this.d == null) {
            this.d = null;
            return;
        }
        String h = cj2.h();
        ej2 b = this.g < this.d.a.size() ? this.d.b(this.g) : cj2.l;
        sx6 sx6Var = new sx6(new MediaInfo(cj2.i(h, b.d).concat("?index=" + this.g + "&attempt=" + this.h), 1, b.a, b.b, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null), null, Boolean.TRUE, -1L, 1.0d, null, null, null, null, null, null, 0L);
        n4f.e("Must be called from the main thread.");
        kg9 kg9Var = this.a;
        if (kg9Var.w()) {
            kg9.x(new pmd(kg9Var, sx6Var, (byte) 1));
        } else {
            kg9.t();
        }
    }

    public final void q(boolean z) {
        if (z) {
            this.g++;
        } else {
            int i = this.h + 1;
            this.h = i;
            if (i > 3) {
                this.h = 0;
                this.g++;
            }
        }
        Log.e("CAST_CLIENT", "next attempt " + this.e + " " + this.g + " " + this.h);
        p();
    }
}
