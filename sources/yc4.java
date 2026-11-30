// default package

import android.graphics.Typeface;
import android.os.Debug;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.time.FastDateFormat;
import org.telegram.messenger.video.MediaCodecVideoConvertor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yc4 {
    public static boolean j = false;
    public static volatile yc4 k;
    public static long l;
    public OutputStreamWriter a;
    public FastDateFormat b;
    public FastDateFormat c;
    public dp3 d;
    public File e;
    public File f;
    public boolean g;
    public OutputStreamWriter h;
    public File i;

    public static void a() {
        File[] listFiles;
        h();
        File P0 = gl.P0();
        if (P0 == null || (listFiles = P0.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            if ((j().e == null || !file.getAbsolutePath().equals(j().e.getAbsolutePath())) && (j().f == null || !file.getAbsolutePath().equals(j().f.getAbsolutePath()))) {
                j();
                file.delete();
            }
        }
    }

    public static void b(String str) {
        if (g11.a) {
            h();
            Log.d("tmessages", str);
            if (j().a != null) {
                j().d.c(new zu2(str, (byte) 4));
            }
        }
    }

    public static void c(boolean z) {
        if (z || System.currentTimeMillis() - l >= 30000) {
            l = System.currentTimeMillis();
            try {
                Debug.dumpHprofData(new File(gl.P0(), j().b.format(System.currentTimeMillis()) + "_heap.hprof").getAbsolutePath());
            } catch (Exception e) {
                g(e, true);
            }
        }
    }

    public static void d(String str) {
        if (g11.a) {
            h();
            Log.e("tmessages", str);
            if (j().a != null) {
                j().d.c(new zu2(str, (byte) 3));
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (g11.a) {
            h();
            Log.e("tmessages", str, th);
            if (j().a != null) {
                j().d.c(new ey3(str, th, (byte) 21));
            }
        }
    }

    public static void f(Throwable th) {
        g(th, true);
    }

    public static void g(Throwable th, boolean z) {
        if (g11.a) {
            if (!(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof xc4) && z) {
                Typeface typeface = gl.a;
                a.a(th);
            }
            byte b = 0;
            if (th.getMessage() != null && th.getMessage().contains("disk image is malformed") && !j) {
                b("copy malformed files");
                j = true;
                File file = new File(a.h(), "malformed_database/");
                file.mkdirs();
                rg7 a0 = rg7.a0(pdc.t0);
                ArrayList arrayList = new ArrayList();
                arrayList.add(a0.c);
                arrayList.add(a0.d);
                arrayList.add(a0.e);
                for (int i = 0; i < arrayList.size(); i++) {
                    try {
                        gl.E((File) arrayList.get(i), new File(file, ((File) arrayList.get(i)).getName()));
                    } catch (IOException e) {
                        g(e, true);
                    }
                }
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.c(new wc4(th, b));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static void h() {
        j().k();
    }

    public static void i(Throwable th, boolean z) {
        if (g11.a) {
            if (th instanceof OutOfMemoryError) {
                j();
                c(false);
            }
            if (z && !(th instanceof InterruptedException) && !(th instanceof MediaCodecVideoConvertor.ConversionCanceledException) && !(th instanceof xc4)) {
                Typeface typeface = gl.a;
                a.a(th);
            }
            h();
            th.printStackTrace();
            if (j().a != null) {
                j().d.c(new wc4(th, (byte) 1));
            } else {
                th.printStackTrace();
            }
        }
    }

    public static yc4 j() {
        yc4 yc4Var;
        yc4 yc4Var2 = k;
        if (yc4Var2 != null) {
            return yc4Var2;
        }
        synchronized (yc4.class) {
            yc4Var = k;
            if (yc4Var == null) {
                yc4Var = new yc4();
                yc4Var.a = null;
                yc4Var.b = null;
                yc4Var.c = null;
                yc4Var.d = null;
                yc4Var.e = null;
                yc4Var.f = null;
                yc4Var.h = null;
                yc4Var.i = null;
                k = yc4Var;
                if (g11.a) {
                    yc4Var.k();
                }
            }
        }
        return yc4Var;
    }

    public static void l(String str) {
        if (g11.a) {
            h();
            Log.w("tmessages", str);
            if (j().a != null) {
                j().d.c(new zu2(str, (byte) 2));
            }
        }
    }

    public final void k() {
        File P0;
        if (this.g) {
            return;
        }
        Locale locale = Locale.US;
        this.b = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss.SSS", locale);
        FastDateFormat fastDateFormat = FastDateFormat.getInstance("dd_MM_yyyy_HH_mm_ss", locale);
        this.c = fastDateFormat;
        String format = fastDateFormat.format(System.currentTimeMillis());
        try {
            P0 = gl.P0();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (P0 == null) {
            return;
        }
        this.e = new File(P0, format + ".txt");
        this.i = new File(P0, format + "_mtproto.txt");
        try {
            this.d = new dp3("logQueue");
            this.e.createNewFile();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(this.e));
            this.a = outputStreamWriter;
            outputStreamWriter.write("-----start log " + format + "-----\n");
            this.a.flush();
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(this.i));
            this.h = outputStreamWriter2;
            outputStreamWriter2.write("-----start log " + format + "-----\n");
            this.h.flush();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.g = true;
    }
}
