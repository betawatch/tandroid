// default package

import java.io.File;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wd4 extends c06 implements ps4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // ps4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = xd4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    xd4.d.remove(file.getAbsolutePath());
                }
                return xbc.a;
            case 1:
                ((if5) this.c).dispose();
                return xbc.a;
            case 2:
                File file2 = (File) ((am8) this.c).invoke();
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
                return ckd.c((jkc) this.c);
        }
    }
}
