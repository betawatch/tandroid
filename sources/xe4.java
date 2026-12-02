// default package

import java.io.File;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xe4 extends c26 implements qt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xe4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // qt4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ye4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ye4.d.remove(file.getAbsolutePath());
                }
                return lec.a;
            case 1:
                ((jh5) this.c).dispose();
                return lec.a;
            case 2:
                File file2 = (File) ((po8) this.c).invoke();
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
                return fnd.c((zmc) this.c);
        }
    }
}
