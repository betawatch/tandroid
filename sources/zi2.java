// default package

import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zi2 extends ef9 {
    public final ff9 a;
    public final ofa b;
    public final me1 c;
    public fj2 d;
    public int e;
    public int f;
    public int g;
    public int h;

    public zi2(me1 me1Var, ofa ofaVar, ff9 ff9Var) {
        this.c = me1Var;
        this.b = ofaVar;
        this.a = ff9Var;
    }

    @Override // ef9
    public final void a() {
        Log.d("CAST_CLIENT", "onAdBreakStatusUpdated " + this.c.a());
    }

    @Override // ef9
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

    @Override // ef9
    public final void c() {
        Log.d("CAST_CLIENT", "onMetadataUpdated " + this.c.a());
    }

    @Override // ef9
    public final void d() {
        Log.d("CAST_CLIENT", "onPreloadStatusUpdated " + this.c.a());
    }

    @Override // ef9
    public final void e() {
        Log.d("CAST_CLIENT", "onQueueStatusUpdated " + this.c.a());
    }

    @Override // ef9
    public final void f() {
        Log.d("CAST_CLIENT", "onSendingRemoteMediaRequest " + this.c.a());
    }

    @Override // ef9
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
        ej2 h2 = this.g < this.d.b.size() ? this.d.h(this.g) : cj2.l;
        hx6 hx6Var = new hx6(new MediaInfo(cj2.i(h, h2.d).concat("?index=" + this.g + "&attempt=" + this.h), 1, h2.a, h2.b, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null), null, Boolean.TRUE, -1L, 1.0d, null, null, null, null, null, null, 0L);
        v2f.e("Must be called from the main thread.");
        ff9 ff9Var = this.a;
        if (ff9Var.w()) {
            ff9.x(new ald(ff9Var, hx6Var, (byte) 1));
        } else {
            ff9.t();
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
