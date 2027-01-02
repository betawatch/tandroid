// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class x7g extends Thread {
    public final r7g a;

    public x7g(String str, r7g r7gVar, int i) {
        super(str);
        this.a = r7gVar;
    }

    public abstract void a();

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        mi4 mi4Var = this.a.d;
        int i = 0;
        if (mi4Var != null) {
            ArrayList arrayList = (ArrayList) mi4Var.I();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.getClass();
                    } catch (Throwable unused) {
                        y65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        a();
        if (mi4Var != null) {
            ArrayList arrayList2 = (ArrayList) mi4Var.I();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y65 y65Var2 = (y65) obj2;
                try {
                    try {
                        y65Var2.getClass();
                    } catch (Throwable unused3) {
                        y65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }
}
