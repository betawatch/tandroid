// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Pair;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xv6 extends pv6 {
    public static xr3 b0;
    public static xr3 c0;
    public int B;
    public final int C;
    public long D;
    public int E;
    public int F;
    public int G;
    public long H;
    public String I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public long N;
    public Boolean O;
    public long P;
    public int Q;
    public boolean R;
    public TLRPC.VideoSize S;
    public int T;
    public int U;
    public volatile boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public wv6 Z;
    public ArrayList a0;

    public xv6(int i, String str, int i2, boolean z, int i3, int i4) {
        this.Q = -1;
        this.B = 0;
        this.C = i;
        this.D = 0L;
        this.I = str;
        this.F = i3;
        this.G = i4;
        this.H = 0L;
        if (z) {
            this.E = i2;
        } else {
            this.J = i2;
        }
        this.b = z;
    }

    @Override // pv6
    public final String a() {
        return this.I;
    }

    @Override // pv6
    public final boolean d() {
        if (this.V) {
            return this.W;
        }
        synchronized (this) {
            if (!this.V) {
                if (!this.b) {
                    k();
                }
                this.V = true;
            }
        }
        return this.W;
    }

    @Override // pv6
    public final void e() {
        if (this.b && this.i != null) {
            new File(this.i).delete();
            this.i = null;
        }
        this.M = false;
        this.N = 0L;
        super.e();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final xv6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        xv6 xv6Var = new xv6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        xv6Var.K = this.K;
        xv6Var.L = this.L;
        xv6Var.M = this.M;
        xv6Var.N = this.N;
        xv6Var.R = this.R;
        xv6Var.S = this.S;
        xv6Var.T = this.T;
        xv6Var.U = this.U;
        xv6Var.O = this.O;
        xv6Var.a = this.a;
        xv6Var.c = this.c;
        xv6Var.h = this.h;
        xv6Var.i = this.i;
        xv6Var.j = this.j;
        xv6Var.k = this.k;
        xv6Var.l = this.l;
        xv6Var.n = this.n;
        xv6Var.o = this.o;
        xv6Var.p = this.p;
        xv6Var.q = this.q;
        xv6Var.r = this.r;
        xv6Var.s = this.s;
        xv6Var.t = this.t;
        xv6Var.u = this.u;
        xv6Var.v = this.v;
        xv6Var.w = this.w;
        xv6Var.m = this.m;
        xv6Var.x = this.x;
        xv6Var.A = this.A;
        xv6Var.g = this.g;
        xv6Var.z = this.z;
        xv6Var.M = this.M;
        xv6Var.N = this.N;
        xv6Var.V = this.V;
        xv6Var.W = this.W;
        xv6Var.m = this.m;
        xv6Var.P = this.P;
        return xv6Var;
    }

    public final void g() {
        if (this.I != null) {
            try {
                new File(this.I).delete();
            } catch (Exception unused) {
            }
        }
        if (this.l != null) {
            try {
                new File(this.l).delete();
            } catch (Exception unused2) {
            }
        }
        if (this.j != null) {
            try {
                new File(this.j).delete();
            } catch (Exception unused3) {
            }
        }
        if (this.h != null) {
            try {
                new File(this.h).delete();
            } catch (Exception unused4) {
            }
        }
        if (this.i != null) {
            try {
                new File(this.i).delete();
            } catch (Exception unused5) {
            }
        }
        if (this.k != null) {
            try {
                new File(this.k).delete();
            } catch (Exception unused6) {
            }
        }
    }

    public final boolean h() {
        if (this.V) {
            return true;
        }
        return this.b && !this.X;
    }

    public final boolean i() {
        Boolean bool = this.O;
        return bool == null ? !hqa.f1 : bool.booleanValue();
    }

    public final boolean j(Runnable runnable, boolean z) {
        if (h()) {
            return true;
        }
        if (runnable != null) {
            ArrayList arrayList = this.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a0 = arrayList;
            }
            if (!arrayList.contains(runnable)) {
                this.a0.add(runnable);
            }
        }
        byte b = 0;
        if (z) {
            if (!this.Y) {
                this.Y = true;
                this.X = true;
                wv6 wv6Var = this.Z;
                if (wv6Var != null) {
                    b0.cancelRunnable(wv6Var);
                    this.Z = null;
                }
                xr3 xr3Var = c0;
                if (xr3Var == null) {
                    xr3Var = new xr3("livePhotoUrgentQueue", true);
                    c0 = xr3Var;
                }
                xr3Var.postRunnable(new wv6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            xr3 xr3Var2 = b0;
            if (xr3Var2 == null) {
                xr3Var2 = new xr3("livePhotoQueue", true);
                b0 = xr3Var2;
            }
            wv6 wv6Var2 = new wv6(this, b);
            this.Z = wv6Var2;
            xr3Var2.postRunnable(wv6Var2);
        }
        return false;
    }

    public final void k() {
        wz0 wz0Var;
        jj2 jj2Var;
        long currentTimeMillis = System.currentTimeMillis();
        dp7 dp7Var = null;
        try {
            wz0Var = wz0.b(new File(this.I));
        } catch (Exception e) {
            zf4.g(e, true);
            wz0Var = null;
        }
        if (wz0Var != null) {
            long j = wz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = wz0Var.b;
            }
        } else {
            try {
                String b = new u84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        jj2Var = ywd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | p88 unused) {
                        rtd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null) {
                        gk9 gk9Var = (gk9) jj2Var.c;
                        dp7 dp7Var2 = null;
                        for (int i = 0; i < gk9Var.d; i++) {
                            dp7 dp7Var3 = (dp7) gk9Var.get(i);
                            String str = dp7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                dp7Var = dp7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                dp7Var2 = dp7Var3;
                            }
                        }
                        if (dp7Var != null && dp7Var2 != null && dp7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - dp7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = jj2Var.b;
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                zf4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        nu9.s("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        Bitmap createBitmap;
        String str;
        Bitmap decodeFile;
        String str2 = this.i;
        if (str2 == null) {
            str2 = this.I;
        }
        Pair P0 = bm.P0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = hkb.q(new rq6(this, (byte) 4), bm.b1(true), bm.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        ov6 ov6Var = this.A;
        Object obj = P0.first;
        if (ov6Var == null) {
            if (((Integer) obj).intValue() != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(((Integer) P0.first).intValue());
                if (((Integer) P0.second).intValue() == 1) {
                    matrix.postScale(-1.0f, 1.0f);
                } else if (((Integer) P0.second).intValue() == 2) {
                    matrix.postScale(1.0f, -1.0f);
                }
                createBitmap = Bitmap.createBitmap(q, 0, 0, q.getWidth(), q.getHeight(), matrix, true);
                q.recycle();
            }
            str = this.l;
            if (str != null) {
                TLRPC.PhotoSize W = fu5.W(q, compressFormat, bm.b1(true), bm.b1(true), 99);
                uf4.I(znc.t0);
                this.h = uf4.M(W, null, true, true).toString();
            } else {
                if (this.A != null) {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(str);
                    decodeFile = PhotoViewer.F(decodeFile2, this.A, null, false);
                    decodeFile2.recycle();
                } else {
                    decodeFile = BitmapFactory.decodeFile(str);
                }
                try {
                    Paint paint = new Paint(3);
                    Bitmap createBitmap2 = Bitmap.createBitmap(q.getWidth(), q.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap2);
                    canvas.drawBitmap(q, 0.0f, 0.0f, paint);
                    canvas.scale(q.getWidth() / decodeFile.getWidth(), q.getHeight() / decodeFile.getHeight());
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                    this.h = PhotoViewer.y0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (decodeFile != null) {
                    decodeFile.recycle();
                }
            }
            if (q == null) {
                q.recycle();
                return;
            }
            return;
        }
        createBitmap = PhotoViewer.F(q, ov6Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
        q.recycle();
        q = createBitmap;
        str = this.l;
        if (str != null) {
        }
        if (q == null) {
        }
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public xv6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.Q = -1;
        this.B = i;
        this.C = i2;
        this.D = j;
        this.I = str;
        this.F = i5;
        this.G = i6;
        this.H = j2;
        this.E = i4;
        this.J = i3;
        this.b = z;
    }
}
