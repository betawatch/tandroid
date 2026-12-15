// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class wfe {
    public static final shf a;

    static {
        shf qfeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            qfeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new mge() : new qfe((byte) 0) : new qfe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = qfe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + rv7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            qfeVar = new qfe((byte) 0);
        }
        a = qfeVar;
    }
}
