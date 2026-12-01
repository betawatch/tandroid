// default package

import java.io.File;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ye4 extends d26 implements rt4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // rt4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ze4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ze4.d.remove(file.getAbsolutePath());
                }
                return jec.a;
            case 1:
                ((kh5) this.c).dispose();
                return jec.a;
            case 2:
                File file2 = (File) ((oo8) this.c).invoke();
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
                return end.c((vmc) this.c);
        }
    }
}
