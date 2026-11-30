// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ym5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ym5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v40 zn7, still in use, count: 8, list:
          (r0v40 zn7) from 0x01ee: IPUT (r2v5 boolean), (r0v40 zn7) (LINE:495) zn7.T boolean
          (r0v40 zn7) from 0x01f0: IGET (r0v40 zn7) A[WRAPPED] (LINE:497) zn7.g0 int[]
          (r0v40 zn7) from 0x01f5: INVOKE (r0v40 zn7), true VIRTUAL call: zn7.R0(boolean):void A[MD:(boolean):void (m)] (LINE:502)
          (r0v40 zn7) from 0x0211: IGET (r3v26 wn7[]) = (r0v40 zn7) (LINE:530) zn7.b wn7[]
          (r0v40 zn7) from 0x027f: IGET (r0v40 zn7) A[WRAPPED] (LINE:640) zn7.V java.util.HashMap
          (r0v40 zn7) from 0x0299: IGET (r0v40 zn7) A[WRAPPED] (LINE:666) zn7.U xn7
          (r0v40 zn7) from 0x0216: IGET (r4v11 tn7[]) = (r0v40 zn7) (LINE:535) zn7.X tn7[]
          (r0v40 zn7) from 0x0209: IGET (r2v13 android.view.View) = (r0v40 zn7) A[Catch: Exception -> 0x0210, TRY_ENTER] (LINE:522) org.telegram.ui.ActionBar.e.fragmentView android.view.View
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    /* JADX WARN: Removed duplicated region for block: B:296:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0566  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int r18) {
        /*
            Method dump skipped, instructions count: 1472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ym5.b(int):void");
    }
}
