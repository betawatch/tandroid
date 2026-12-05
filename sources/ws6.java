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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ws6 extends ps6 {
    public static wq3 b0;
    public static wq3 c0;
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
    public vs6 Z;
    public ArrayList a0;

    public ws6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // ps6
    public final String a() {
        return this.I;
    }

    @Override // ps6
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

    @Override // ps6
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
    public final ws6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ws6 ws6Var = new ws6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ws6Var.K = this.K;
        ws6Var.L = this.L;
        ws6Var.M = this.M;
        ws6Var.N = this.N;
        ws6Var.R = this.R;
        ws6Var.S = this.S;
        ws6Var.T = this.T;
        ws6Var.U = this.U;
        ws6Var.O = this.O;
        ws6Var.a = this.a;
        ws6Var.c = this.c;
        ws6Var.h = this.h;
        ws6Var.i = this.i;
        ws6Var.j = this.j;
        ws6Var.k = this.k;
        ws6Var.l = this.l;
        ws6Var.n = this.n;
        ws6Var.o = this.o;
        ws6Var.p = this.p;
        ws6Var.q = this.q;
        ws6Var.r = this.r;
        ws6Var.s = this.s;
        ws6Var.t = this.t;
        ws6Var.u = this.u;
        ws6Var.v = this.v;
        ws6Var.w = this.w;
        ws6Var.m = this.m;
        ws6Var.x = this.x;
        ws6Var.A = this.A;
        ws6Var.g = this.g;
        ws6Var.z = this.z;
        ws6Var.M = this.M;
        ws6Var.N = this.N;
        ws6Var.V = this.V;
        ws6Var.W = this.W;
        ws6Var.m = this.m;
        ws6Var.P = this.P;
        return ws6Var;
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
        return bool == null ? !tla.d1 : bool.booleanValue();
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
                vs6 vs6Var = this.Z;
                if (vs6Var != null) {
                    b0.cancelRunnable(vs6Var);
                    this.Z = null;
                }
                wq3 wq3Var = c0;
                if (wq3Var == null) {
                    wq3Var = new wq3("livePhotoUrgentQueue", true);
                    c0 = wq3Var;
                }
                wq3Var.postRunnable(new vs6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            wq3 wq3Var2 = b0;
            if (wq3Var2 == null) {
                wq3Var2 = new wq3("livePhotoQueue", true);
                b0 = wq3Var2;
            }
            vs6 vs6Var2 = new vs6(this, b);
            this.Z = vs6Var2;
            wq3Var2.postRunnable(vs6Var2);
        }
        return false;
    }

    public final void k() {
        qz0 qz0Var;
        oi2 oi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        zl7 zl7Var = null;
        try {
            qz0Var = qz0.b(new File(this.I));
        } catch (Exception e) {
            ef4.g(e, true);
            qz0Var = null;
        }
        if (qz0Var != null) {
            long j = qz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = qz0Var.b;
            }
        } else {
            try {
                String b = new z74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        oi2Var = vqd.a(b);
                    } catch (NumberFormatException | o48 | XmlPullParserException unused) {
                        qnd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null) {
                        yf9 yf9Var = (yf9) oi2Var.c;
                        zl7 zl7Var2 = null;
                        for (int i = 0; i < yf9Var.d; i++) {
                            zl7 zl7Var3 = (zl7) yf9Var.get(i);
                            String str = zl7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                zl7Var = zl7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                zl7Var2 = zl7Var3;
                            }
                        }
                        if (zl7Var != null && zl7Var2 != null && zl7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - zl7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = oi2Var.b;
                            } catch (Exception e2) {
                                ef4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ef4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        io9.r("ms", sb);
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
        Pair O0 = pl.O0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = lfb.q(new mq6(this, (byte) 2), pl.Z0(true), pl.Z0(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        os6 os6Var = this.A;
        Object obj = O0.first;
        if (os6Var == null) {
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
                TLRPC.PhotoSize W = kr5.W(q, compressFormat, pl.Z0(true), pl.Z0(true), 99);
                ze4.H(nic.t0);
                this.h = ze4.L(W, null, true, true).toString();
            } else {
                if (this.A != null) {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(str);
                    decodeFile = PhotoViewer.E(decodeFile2, this.A, null, false);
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
                    ef4.g(e, true);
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
        createBitmap = PhotoViewer.E(q, os6Var, new int[]{((Integer) obj).intValue(), ((Integer) O0.second).intValue()}, true);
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

    public ws6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
