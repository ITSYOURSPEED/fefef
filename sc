-- SETTINGS
local emotes = {
    {Name = "BlackPinkVenom", ID = 14548620495},
    {Name = "Twice Strategy", ID = 97311229290836},
    {Name = "BreakDance", ID = 10714003221},
    {Name = "Whip And Nae Nae", ID = 10714392953},
    {Name = "Rose On The Ground", ID = 15679624464},
    {Name = "DolphinDance", ID = 10714068222},
    {Name = "dearalice", ID = 134318425949290},
    {Name = "BlockPartier", ID = 10713988674},
    {Name = "Kick It Dance Move", ID = 12259826609},
    {Name = "Altego", ID = 107875941017127},
    {Name = "BlackPinkLisaMoney", ID = 15679623052},
    {Name = "SaturdayDance", ID = 10714382522},
    {Name = "BunnyHop", ID = 4641985101},
    {Name = "TMNT Dance", ID = 18665811005},
    {Name = "KatsEyeTouch", ID = 135876612109535},
    {Name = "Daves Spin Move", ID = 16272432203},
    {Name = "Tommy Archer", ID = 13823324057},
    {Name = "KillThisLove", ID = 16181798319},
    {Name = "BlackPinkSickGirls", ID = 16874472321},
    {Name = "StarSHips", ID = 15571453761},
    {Name = "SpongeBobDance", ID = 18443245017},
    {Name = "ArmWave", ID = 5915648213},
    {Name = "TakeMeUnder", ID = 10714345459},
    {Name = "TwiceTakeDown2", ID = 127104635954695},
    {Name = "NbaMonsterDunk", ID = 132748833449150},
    {Name = "PattyCake", ID = 71243990877913},
    {Name = "YOU ARE DEAD!", ID = 16646423316},
    {Name = "Rodeo", ID = 10714395175},
    {Name = "Frosty Flair", ID = 10214311282},
    {Name = "UsaBrakinMove", ID = 18526288497},
    {Name = "ThanosHappyJump", ID = 97611664803614},
    {Name = "PaNINIDance", ID = 10714394082},
    {Name = "LEan", ID = 10147823318},
    {Name = "OpeningNight", ID = 133110725387025},
    {Name = "Dragons", ID = 15689279687},
    {Name = "Slayyyyy", ID = 107328256323990},
    {Name = "HighKick", ID = 14022936101},
    {Name = "Griddy", ID = 117535973356048},
    {Name = "Defaultdance", ID = 139771007418981},
    {Name = "/e Dance2R6Ver", ID = 116571017721759},
    {Name = "Scenario", ID = 113456255432422},
    {Name = "ElectroShuffle", ID = 138727713064496},
    {Name = "Orange Justice", ID = 95127716920692},
    {Name = "RideThePony", ID = 119284187579961},
	{Name = "Vroom", ID = 18526397037},
}

local player = game.Players.LocalPlayer
local guiName = "EmoteGUI"

-- Delete GUI if already exists (toggle OFF)
local existingGui = player:FindFirstChild("PlayerGui"):FindFirstChild(guiName)
if existingGui then
    existingGui:Destroy()
    return
end

-- Create ScreenGui
local screenGui = Instance.new("ScreenGui")
screenGui.Name = guiName
screenGui.ResetOnSpawn = false
screenGui.IgnoreGuiInset = true
screenGui.Parent = player:WaitForChild("PlayerGui")

-- Create ScrollingFrame (taller version)
local scrollFrame = Instance.new("ScrollingFrame")
scrollFrame.Size = UDim2.new(0, 240, 0, 720) -- ⬅️ Taller GUI
scrollFrame.Position = UDim2.new(1, -250, 0, 40) -- ⬅️ Slightly higher
scrollFrame.CanvasSize = UDim2.new(0, 0, 0, #emotes * 50)
scrollFrame.ScrollBarThickness = 8
scrollFrame.BackgroundColor3 = Color3.fromRGB(30, 30, 30)
scrollFrame.BorderSizePixel = 0
scrollFrame.Parent = screenGui

-- Button layout
local padding = 5
local buttonHeight = 40
local buttonWidth = 220

-- Create Buttons
for i, emote in ipairs(emotes) do
    local button = Instance.new("TextButton")
    button.Size = UDim2.new(0, buttonWidth, 0, buttonHeight)
    button.Position = UDim2.new(0, 10, 0, (buttonHeight + padding) * (i - 1))
    button.Text = emote.Name
    button.BackgroundColor3 = Color3.fromRGB(40, 40, 40)
    button.TextColor3 = Color3.new(1, 1, 1)
    button.Font = Enum.Font.GothamBold
    button.TextSize = 14
    button.Parent = scrollFrame

    button.MouseButton1Click:Connect(function()
        local char = player.Character
        if char and char:FindFirstChild("Humanoid") then
            for _, track in pairs(char.Humanoid:GetPlayingAnimationTracks()) do
                track:Stop()
            end
            local anim = Instance.new("Animation")
            anim.AnimationId = "rbxassetid://" .. emote.ID
            local animTrack = char.Humanoid:LoadAnimation(anim)
            animTrack:Play()
            animTrack:AdjustSpeed(2.7)
        end
    end)
end
