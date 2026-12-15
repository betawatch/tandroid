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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wu6 extends ou6 {
    public static ur3 b0;
    public static ur3 c0;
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
    public vu6 Z;
    public ArrayList a0;

    public wu6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // ou6
    public final String a() {
        return this.I;
    }

    @Override // ou6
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

    @Override // ou6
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
    public final wu6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        wu6 wu6Var = new wu6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        wu6Var.K = this.K;
        wu6Var.L = this.L;
        wu6Var.M = this.M;
        wu6Var.N = this.N;
        wu6Var.R = this.R;
        wu6Var.S = this.S;
        wu6Var.T = this.T;
        wu6Var.U = this.U;
        wu6Var.O = this.O;
        wu6Var.a = this.a;
        wu6Var.c = this.c;
        wu6Var.h = this.h;
        wu6Var.i = this.i;
        wu6Var.j = this.j;
        wu6Var.k = this.k;
        wu6Var.l = this.l;
        wu6Var.n = this.n;
        wu6Var.o = this.o;
        wu6Var.p = this.p;
        wu6Var.q = this.q;
        wu6Var.r = this.r;
        wu6Var.s = this.s;
        wu6Var.t = this.t;
        wu6Var.u = this.u;
        wu6Var.v = this.v;
        wu6Var.w = this.w;
        wu6Var.m = this.m;
        wu6Var.x = this.x;
        wu6Var.A = this.A;
        wu6Var.g = this.g;
        wu6Var.z = this.z;
        wu6Var.M = this.M;
        wu6Var.N = this.N;
        wu6Var.V = this.V;
        wu6Var.W = this.W;
        wu6Var.m = this.m;
        wu6Var.P = this.P;
        return wu6Var;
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
        return bool == null ? !joa.e1 : bool.booleanValue();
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
                vu6 vu6Var = this.Z;
                if (vu6Var != null) {
                    b0.cancelRunnable(vu6Var);
                    this.Z = null;
                }
                ur3 ur3Var = c0;
                if (ur3Var == null) {
                    ur3Var = new ur3("livePhotoUrgentQueue", true);
                    c0 = ur3Var;
                }
                ur3Var.postRunnable(new vu6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            ur3 ur3Var2 = b0;
            if (ur3Var2 == null) {
                ur3Var2 = new ur3("livePhotoQueue", true);
                b0 = ur3Var2;
            }
            vu6 vu6Var2 = new vu6(this, b);
            this.Z = vu6Var2;
            ur3Var2.postRunnable(vu6Var2);
        }
        return false;
    }

    public final void k() {
        a01 a01Var;
        jj2 jj2Var;
        long currentTimeMillis = System.currentTimeMillis();
        bo7 bo7Var = null;
        try {
            a01Var = a01.b(new File(this.I));
        } catch (Exception e) {
            cg4.g(e, true);
            a01Var = null;
        }
        if (a01Var != null) {
            long j = a01Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = a01Var.b;
            }
        } else {
            try {
                String b = new x84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        jj2Var = rtd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | y68 unused) {
                        nqd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null) {
                        li9 li9Var = (li9) jj2Var.c;
                        bo7 bo7Var2 = null;
                        for (int i = 0; i < li9Var.d; i++) {
                            bo7 bo7Var3 = (bo7) li9Var.get(i);
                            String str = bo7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                bo7Var = bo7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                bo7Var2 = bo7Var3;
                            }
                        }
                        if (bo7Var != null && bo7Var2 != null && bo7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - bo7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = jj2Var.b;
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                cg4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        ss9.r("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c1  */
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
        Pair O0 = bm.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = iib.q(new ws6(this, (byte) 2), bm.a1(true), bm.a1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        nu6 nu6Var = this.A;
        Object obj = O0.first;
        if (nu6Var == null) {
            if (((Integer) obj).intValue() != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(((Integer) O0.first).intValue());
                if (((Integer) O0.second).intValue() == 1) {
                    matrix.postScale(-1.0f, 1.0f);
                } else if (((Integer) O0.second).intValue() == 2) {
                    matrix.postScale(1.0f, -1.0f);
                }
                createBitmap = Bitmap.createBitmap(q, 0, 0, q.getWidth(), q.getHeight(), matrix, true);
                q.recycle();
            }
            str = this.l;
            if (str != null) {
                TLRPC.PhotoSize W = ut5.W(q, compressFormat, bm.a1(true), bm.a1(true), 99);
                xf4.H(ilc.t0);
                this.h = xf4.L(W, null, true, true).toString();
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
                    this.h = PhotoViewer.x0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    cg4.g(e, true);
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
        createBitmap = PhotoViewer.F(q, nu6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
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

    public wu6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
