// default package

import java.io.File;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yg4 extends l56 implements ov4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yg4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // ov4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = zg4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    zg4.d.remove(file.getAbsolutePath());
                }
                return fjc.a;
            case 1:
                ((rk5) this.c).dispose();
                return fjc.a;
            case 2:
                File file2 = (File) ((ps8) this.c).invoke();
                String name = file2.getName();
                name.getClass();
                int lastIndexOf = name.lastIndexOf(46, name.length() - 1);
                if ((lastIndexOf != -1 ? name.substring(lastIndexOf + 1, name.length()) : "").equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    absoluteFile.getClass();
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                return csd.c((trc) this.c);
        }
    }
}
