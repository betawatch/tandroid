// default package

import java.io.File;
import java.util.ArrayList;
import java.util.logging.Level;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wx7 {
    public final ArrayList a;

    public wx7(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.a = new ArrayList();
                break;
        }
    }

    public final void a() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj != null) {
                mvd.f();
                return;
            } else {
                try {
                    throw null;
                } catch (Exception e) {
                    by7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                }
            }
        }
        arrayList.clear();
    }

    public final void b(StringBuilder sb) {
        sb.append(((Boolean) jl4.n(1, this.a)).booleanValue() ? "</ol>" : "</ul>");
    }

    public final void c(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            b(sb);
        }
    }
}
