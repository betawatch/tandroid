// default package

import java.io.File;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vh4 extends y56 implements vw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // vw4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = wh4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    wh4.d.remove(file.getAbsolutePath());
                }
                return a8f.a;
            case 1:
                ((al5) this.c).dispose();
                return a8f.a;
            case 2:
                File file2 = (File) ((du8) this.c).invoke();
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
                return xig.c((oif) this.c);
        }
    }
}
