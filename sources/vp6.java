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
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vp6 extends pp6 {
    public static lp3 b0;
    public static lp3 c0;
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
    public hbd S;
    public int T;
    public int U;
    public volatile boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public up6 Z;
    public ArrayList a0;

    public vp6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    @Override // pp6
    public final String a() {
        return this.I;
    }

    @Override // pp6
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

    @Override // pp6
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
    public final vp6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        vp6 vp6Var = new vp6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        vp6Var.K = this.K;
        vp6Var.L = this.L;
        vp6Var.M = this.M;
        vp6Var.N = this.N;
        vp6Var.R = this.R;
        vp6Var.S = this.S;
        vp6Var.T = this.T;
        vp6Var.U = this.U;
        vp6Var.O = this.O;
        vp6Var.a = this.a;
        vp6Var.c = this.c;
        vp6Var.h = this.h;
        vp6Var.i = this.i;
        vp6Var.j = this.j;
        vp6Var.k = this.k;
        vp6Var.l = this.l;
        vp6Var.n = this.n;
        vp6Var.o = this.o;
        vp6Var.p = this.p;
        vp6Var.q = this.q;
        vp6Var.r = this.r;
        vp6Var.s = this.s;
        vp6Var.t = this.t;
        vp6Var.u = this.u;
        vp6Var.v = this.v;
        vp6Var.w = this.w;
        vp6Var.m = this.m;
        vp6Var.x = this.x;
        vp6Var.A = this.A;
        vp6Var.g = this.g;
        vp6Var.z = this.z;
        vp6Var.M = this.M;
        vp6Var.N = this.N;
        vp6Var.V = this.V;
        vp6Var.W = this.W;
        vp6Var.m = this.m;
        vp6Var.P = this.P;
        return vp6Var;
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
        return bool == null ? !yda.e1 : bool.booleanValue();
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
                up6 up6Var = this.Z;
                if (up6Var != null) {
                    b0.cancelRunnable(up6Var);
                    this.Z = null;
                }
                lp3 lp3Var = c0;
                if (lp3Var == null) {
                    lp3Var = new lp3("livePhotoUrgentQueue", true);
                    c0 = lp3Var;
                }
                lp3Var.postRunnable(new up6(this, b));
            }
        } else if (!this.X) {
            this.X = true;
            lp3 lp3Var2 = b0;
            if (lp3Var2 == null) {
                lp3Var2 = new lp3("livePhotoQueue", true);
                b0 = lp3Var2;
            }
            up6 up6Var2 = new up6(this, b);
            this.Z = up6Var2;
            lp3Var2.postRunnable(up6Var2);
        }
        return false;
    }

    public final void k() {
        rz0 rz0Var;
        mg2 mg2Var;
        long currentTimeMillis = System.currentTimeMillis();
        hi7 hi7Var = null;
        try {
            rz0Var = rz0.b(new File(this.I));
        } catch (Exception e) {
            xc4.g(e, true);
            rz0Var = null;
        }
        if (rz0Var != null) {
            long j = rz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = rz0Var.b;
            }
        } else {
            try {
                String b = new m54(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        mg2Var = jrg.a(b);
                    } catch (NumberFormatException | XmlPullParserException | u18 unused) {
                        dog.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        mg2Var = null;
                    }
                    if (mg2Var != null) {
                        da9 da9Var = (da9) mg2Var.c;
                        hi7 hi7Var2 = null;
                        for (int i = 0; i < da9Var.d; i++) {
                            hi7 hi7Var3 = (hi7) da9Var.get(i);
                            String str = hi7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                hi7Var = hi7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                hi7Var2 = hi7Var3;
                            }
                        }
                        if (hi7Var != null && hi7Var2 != null && hi7Var2.c > 0) {
                            try {
                                long length = new File(this.I).length() - hi7Var2.c;
                                this.b = true;
                                this.W = true;
                                this.m = length;
                                this.P = mg2Var.b;
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                xc4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        s98.q("ms", sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c3  */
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
        Pair P0 = pm.P0(str2);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        Bitmap q = s5b.q(new l36(this, (byte) 10), pm.b1(true), pm.b1(true), 0, true);
        if (this.h != null) {
            new File(this.h).delete();
            this.h = null;
        }
        op6 op6Var = this.A;
        Object obj = P0.first;
        if (op6Var == null) {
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
                qnc X = uo5.X(q, compressFormat, pm.b1(true), pm.b1(true), 99);
                sc4.I(yhf.w0);
                this.h = sc4.M(X, null, true, true).toString();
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
                    this.h = PhotoViewer.y0();
                    createBitmap2.compress(compressFormat, 99, new FileOutputStream(this.h));
                } catch (Exception e) {
                    xc4.g(e, true);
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
        createBitmap = PhotoViewer.E(q, op6Var, new int[]{((Integer) obj).intValue(), ((Integer) P0.second).intValue()}, true);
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

    public vp6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
